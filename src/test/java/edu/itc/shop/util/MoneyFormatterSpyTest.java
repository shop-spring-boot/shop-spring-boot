package edu.itc.shop.util;

import java.util.Locale;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class MoneyFormatterSpyTest {

    @Spy
    MoneyFormatter formatter = new MoneyFormatter(Locale.GERMANY);

    @Test
    void realMethodFormatsTheAmountAndADoReturnStubsOneCase() {
        assertThat(formatter.format(Money.of("49.90"))).isEqualTo("49,90 €");

        doReturn("n/a").when(formatter).format(Money.ZERO);

        assertThat(formatter.format(Money.ZERO)).isEqualTo("n/a");
        assertThat(formatter.format(Money.of("49.90"))).isEqualTo("49,90 €");

        verify(formatter, times(2)).format(Money.of("49.90"));
    }
}
