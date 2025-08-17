package ru.vsavushkin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static ru.vsavushkin.CurrencyDenomination.*;

public class ATMTest {

    private ATM atm;

    @BeforeEach
    void setUp() {
        Map<CurrencyDenomination, Integer> initial = Map.of(
                FIVE_THOUSANDS, 2,
                THOUSAND, 3,
                FIVE_HUNDREDS, 4,
                HUNDRED, 5,
                FIFTY, 6
        );
        atm = new ATM(initial);
    }

    @Test
    void testTotal() {
        long expectedTotal = 10000 + 3000 + 2000 + 500 + 300;
        assertEquals(expectedTotal, atm.total());
    }

    @Test
    void testPullUpExactAmount() {
        Map<CurrencyDenomination, Integer> result = atm.pullUp(550);

        assertEquals(1, result.get(FIVE_HUNDREDS));
        assertEquals(1, result.get(FIFTY));

        long expectedTotalAfter = 15800 - 550;
        assertEquals(expectedTotalAfter, atm.total());
    }

    @Test
    void testPullUpLargeAmount() {
        Map<CurrencyDenomination, Integer> result = atm.pullUp(5000);

        assertEquals(1, result.get(FIVE_THOUSANDS));

        long expectedTotalAfter = 15800 - 5000;
        assertEquals(expectedTotalAfter, atm.total());
    }

    @Test
    void testPullUpImpossibleAmount() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> atm.pullUp(125));
        assertEquals("Нет нужной суммы.", ex.getMessage());
    }

    @Test
    void testCountAndCurrencies() {
        String state = atm.countAndCurrencies();
        assertTrue(state.contains("5000=2"));
        assertTrue(state.contains("1000=3"));
        assertTrue(state.contains("500=4"));
        assertTrue(state.contains("100=5"));
        assertTrue(state.contains("50=6"));
    }

    @Test
    void testPullUpConsumesBillsCorrectly() {
        atm.pullUp(5000);

        String state = atm.countAndCurrencies();
        assertTrue(state.contains("5000=1"));
    }
}
