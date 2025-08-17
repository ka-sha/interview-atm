package ru.vsavushkin;

import java.util.*;

/**
 * Банкомат.
 * Инициализируется набором купюр и умеет выдавать купюры для заданной суммы, либо отвечать отказом.
 * При выдаче купюры списываются с баланса банкомата.
 * Допустимые номиналы: 50₽, 100₽, 500₽, 1000₽, 5000₽.
 */
class ATM {
    private final EnumMap<CurrencyDenomination, Integer> countCurrencies;

    public ATM(Map<CurrencyDenomination, Integer> countCurrencies) {
        this.countCurrencies = new EnumMap<>(CurrencyDenomination.class);
        this.countCurrencies.putAll(countCurrencies);
    }

    public Map<CurrencyDenomination, Integer> pullUp(long amount) {
        Map<CurrencyDenomination, Integer> resultCurrencies = new EnumMap<>(CurrencyDenomination.class);
        Map<CurrencyDenomination, Integer> tempCountCurrencies = new EnumMap<>(CurrencyDenomination.class);
        tempCountCurrencies.putAll(countCurrencies);

        for (Map.Entry<CurrencyDenomination, Integer> entry : tempCountCurrencies.entrySet()) {

            while (amount > 0 && amount >= entry.getKey().getDenomination() && entry.getValue() > 0) {
                resultCurrencies.merge(entry.getKey(), 1, Integer::sum);
                amount -= entry.getKey().getDenomination();
                entry.setValue(entry.getValue() - 1);
            }
        }

        if (amount == 0) {
            countCurrencies.clear();
            countCurrencies.putAll(tempCountCurrencies);
            return resultCurrencies;
        } else {
            throw new IllegalArgumentException("Нет нужной суммы.");
        }
    }

    public long total() {
        long total = 0;
        for (Map.Entry<CurrencyDenomination, Integer> entry : this.countCurrencies.entrySet()) {
            total += (long) entry.getKey().getDenomination() * entry.getValue();
        }
        return total;
    }

    public String countAndCurrencies() {
        return countCurrencies.toString();
    }
}
