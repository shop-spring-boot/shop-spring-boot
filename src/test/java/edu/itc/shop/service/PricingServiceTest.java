package edu.itc.shop.service;

import java.math.BigDecimal;
import java.util.List;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DisplayName("PricingService")
class PricingServiceTest {

    private static TaxTable taxes;

    private PricingService pricing;

    @BeforeAll
    static void loadTaxTable() {
        taxes = TaxTable.load("eu-2026");
    }

    @BeforeEach
    void createService() {
        pricing = new PricingService(taxes);
    }

    @AfterEach
    void dropService() {
        pricing = null;
    }

    @Test
    @DisplayName("gross() adds 19 % VAT in Germany: 10.00 becomes 11.90 EUR")
    void grossAddsGermanVat() {
        Money net = Money.of("10.00");

        Money gross = pricing.gross(net, "DE");

        assertAll("gross",
                () -> assertEquals(new BigDecimal("11.90"), gross.amount()),
                () -> assertEquals(Money.EUR, gross.currency()),
                () -> assertEquals(3, pricing.breakdown(net, "DE").size()));
    }

    @Test
    @DisplayName("breakdown() lists net, VAT and gross in this order")
    void breakdownListsNetVatAndGross() {
        List<PriceLine> lines = pricing.breakdown(Money.of("100.00"), "FR");

        assertThat(lines)
                .extracting(PriceLine::label, PriceLine::amount)
                .containsExactly(
                        tuple("net", Money.of("100.00")),
                        tuple("VAT 20 %", Money.of("20.00")),
                        tuple("gross", Money.of("120.00")));
    }

    @Nested
    @DisplayName("when the country is unknown")
    class WhenCountryIsUnknown {

        @Test
        @DisplayName("gross() throws and the message names the country")
        void grossIsRejected() {
            var ex = assertThrows(IllegalArgumentException.class,
                    () -> pricing.gross(Money.of("10.00"), "XX"));

            assertThat(ex.getMessage()).contains("XX");
        }

        @Test
        @DisplayName("breakdown() throws as well")
        void breakdownIsRejected() {
            var ex = assertThrows(IllegalArgumentException.class,
                    () -> pricing.breakdown(Money.of("10.00"), "XX"));

            assertThat(ex.getMessage()).contains("XX");
        }
    }
}
