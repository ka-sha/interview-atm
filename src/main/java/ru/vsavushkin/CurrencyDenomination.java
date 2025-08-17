package ru.vsavushkin;

public enum CurrencyDenomination {
    FIVE_THOUSANDS(5000),
    THOUSAND(1000),
    FIVE_HUNDREDS(500),
    HUNDRED(100),
    FIFTY(50);

    private final int denomination;

    CurrencyDenomination(int denomination) {
        this.denomination = denomination;
    }

    public int getDenomination() {
        return denomination;
    }

    @Override
    public String toString() {
        return Integer.toString(denomination);
    }
}
