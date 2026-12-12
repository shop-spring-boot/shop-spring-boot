package edu.itc.shop.web;

import java.util.Optional;

import edu.itc.shop.domain.Product;
import edu.itc.shop.repository.ProductRepository;
import edu.itc.shop.security.JwtService;
import edu.itc.shop.security.SecurityConfig;
import edu.itc.shop.util.MoneyFormatter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

/**
 * The public product page needs no token (see {@code SecurityConfig}: only {@code /api/**} needs one),
 * so {@code SecurityConfig} is imported to prove that, not to require a user.
 */
@WebMvcTest(ProductPageController.class)
@Import(SecurityConfig.class)
class ProductPageControllerTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    ProductRepository products;

    @MockitoBean
    MoneyFormatter formatter;

    @MockitoBean
    JwtService jwtService;

    @Test
    void showsTheProductPageWithoutAToken() {
        Product product = aProduct()
                .withSku("KB-01").withName("Mechanical Keyboard").withPriceCents(4990).withStock(5).build();
        given(products.findBySku("KB-01")).willReturn(Optional.of(product));
        given(formatter.format(any())).willReturn("49,90 €");

        assertThat(mvc.get().uri("/products/KB-01"))
                .hasStatusOk()
                .hasViewName("product")
                .bodyText().contains("Mechanical Keyboard", "KB-01", "49,90 €", "5 in stock");
    }

    @Test
    void unknownSkuIs404() {
        given(products.findBySku("nope")).willReturn(Optional.empty());

        assertThat(mvc.get().uri("/products/nope")).hasStatus(HttpStatus.NOT_FOUND);
    }
}
