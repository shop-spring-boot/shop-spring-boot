package edu.itc.shop.regression;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import edu.itc.shop.domain.Money;
import edu.itc.shop.domain.Percent;
import edu.itc.shop.domain.Product;
import edu.itc.shop.repository.ProductRepository;
import edu.itc.shop.service.InsufficientStockException;
import edu.itc.shop.service.PriceClient;
import edu.itc.shop.service.PricingService;
import edu.itc.shop.service.ProductService;
import edu.itc.shop.service.TaxTable;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static edu.itc.shop.testing.Products.keyboard;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * One test per bug report, written first against the live (buggy) code, watched failing, then fixed
 * in {@code src/main}. See the commit history for the red-then-green pair of each one.
 */
@ExtendWith(MockitoExtension.class)
class RegressionTest {

    @Mock
    ProductRepository repo;

    @Mock
    PriceClient prices;

    final Clock clock = Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC);

    ProductService service;

    @BeforeEach
    void setUp() {
        service = new ProductService(repo, prices, clock);
    }

    /**
     * Bug #101: "Restocking with a negative delta larger than the stock leaves the stock negative."
     * Reported 2026-09-18 by support. {@link ProductService#restock} compared {@code stock + delta + 1}
     * against zero instead of {@code stock + delta}, so a delta of exactly {@code -(stock + 1)} slipped
     * through unrejected and left the stock at {@code -1}.
     */
    @Test
    void bug101_restockBelowZeroIsRejectedAndStockIsUnchanged() {
        Product product = aProduct().withStock(5).build();
        when(repo.findById(1L)).thenReturn(Optional.of(product));

        assertThatThrownBy(() -> service.restock(1L, -6))
                .isInstanceOf(InsufficientStockException.class);

        assertThat(product.stock()).isEqualTo(5);
        verify(repo, never()).save(any());
    }

    /**
     * Bug #102: "Searching 'keyboard ' with a trailing space returns nothing, although the product
     * exists." {@link ProductService#search} passed the query straight to the derived query without
     * trimming it, so a trailing or leading space defeated an otherwise matching search.
     */
    @Test
    void bug102_searchTrimsLeadingAndTrailingWhitespace() {
        when(repo.findByNameContainingIgnoreCase("keyboard")).thenReturn(List.of(keyboard()));

        List<ProductDto> found = service.search("  keyboard \t");

        assertThat(found).extracting(ProductDto::sku).containsExactly("KB-01");
    }

    /**
     * Bug #103: "A 33 % discount on 10.00 shows 6.69 in the cart but 6.70 on the invoice."
     * {@link PricingService#discounted} rounded {@code HALF_EVEN} while {@link Money} (and so the
     * cart, via {@link Money#percentOff}) rounds {@code HALF_UP}; 33 % on 10.00 happens to land on an
     * exact value under either mode, but a half-cent result exposes the mismatch directly: 50 % off
     * 0.05 is 0.025, which used to round down to 0.02 here while the cart showed 0.03.
     */
    @Test
    void bug103_discountedAgreesWithMoneyPercentOffOnAHalfCentCase() {
        PricingService pricing = new PricingService(TaxTable.load("eu-2026"));
        Money net = Money.of("0.05");
        Percent off = Percent.of(50);

        assertThat(pricing.discounted(net, off)).isEqualTo(net.percentOff(off));
    }
}
