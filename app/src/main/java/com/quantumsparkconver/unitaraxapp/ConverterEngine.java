package com.quantumsparkconver.unitaraxapp;

/**
 * Linear unit conversion via base unit.
 * toBaseFactor = how many base units per 1 unit (e.g. 1 km = 1000 m).
 * value_in_base = value * fromToBaseFactor
 * value_in_to = value_in_base / toToBaseFactor = value * fromToBaseFactor / toToBaseFactor
 */
public final class ConverterEngine {

    private ConverterEngine() {}

    /**
     * Convert from one unit to another using base-unit factors.
     * result = value * (fromToBaseFactor / toToBaseFactor)
     */
    public static double convertLinear(double value, double fromToBaseFactor, double toToBaseFactor) {
        if (fromToBaseFactor == 0 || toToBaseFactor == 0) return Double.NaN;
        return value * (fromToBaseFactor / toToBaseFactor);
    }
}
