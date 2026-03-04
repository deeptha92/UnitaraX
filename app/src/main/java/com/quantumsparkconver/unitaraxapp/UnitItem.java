package com.quantumsparkconver.unitaraxapp;

/**
 * Represents a unit with name, symbol, and conversion factor to base unit.
 */
public class UnitItem {
    private final String name;
    private final String symbol;
    private final double toBaseFactor;

    public UnitItem(String name, String symbol, double toBaseFactor) {
        this.name = name;
        this.symbol = symbol;
        this.toBaseFactor = toBaseFactor;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getToBaseFactor() {
        return toBaseFactor;
    }

    @Override
    public String toString() {
        return name + " (" + symbol + ")";
    }
}
