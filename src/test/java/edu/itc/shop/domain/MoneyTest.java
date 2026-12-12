package edu.itc.shop.domain;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Money")
class MoneyTest {

    @Test
    @DisplayName("of() keeps two decimals")
    void ofKeepsScale() {
        Money money = Money.of("10.00");

        assertEquals(2, money.amount().scale());
        assertEquals(new BigDecimal("10.00"), money.amount());
    }

    @Test
    @DisplayName("plus() adds two amounts of the same currency")
    void plusAddsTwoAmounts() {
        Money sum = Money.of("10.00").plus(Money.of("2.50"));

        assertEquals(Money.of("12.50"), sum);
    }

    @Test
    @DisplayName("times() multiplies the amount by a factor")
    void timesMultipliesTheAmount() {
        Money threeUnits = Money.of("4.99").times(3);

        assertEquals(Money.of("14.97"), threeUnits);
    }

    @Test
    @DisplayName("a negative amount is rejected")
    void negativeAmountIsRejected() {
        var ex = assertThrows(IllegalArgumentException.class, () -> Money.of("-1.00"));

        assertThat(ex.getMessage()).contains("negative");
    }

    @Test
    @DisplayName("amounts in different currencies cannot be added")
    void differentCurrenciesCannotBeAdded() {
        Money euros = Money.of("1.00");
        Money dollars = new Money(new BigDecimal("1.00"), Currency.getInstance("USD"));

        var ex = assertThrows(IllegalArgumentException.class, () -> euros.plus(dollars));

        assertThat(ex.getMessage()).contains("currencies differ");
    }

    @Nested
    @DisplayName("rounding")
    class Rounding {

        @Test
        @DisplayName("a third decimal is rounded half-up: 10.005 becomes 10.01")
        void thirdDecimalIsRoundedHalfUp() {
            Money money = Money.of("10.005");

            assertEquals(new BigDecimal("10.01"), money.amount());
        }

        @Test
        @DisplayName("15 % off 100.00 is 85.00")
        void percentOffReducesTheAmount() {
            Money discounted = Money.of("100.00").percentOff(Percent.of(15));

            assertEquals(Money.of("85.00"), discounted);
        }
    }
}
