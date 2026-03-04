package com.quantumsparkconver.unitaraxapp;

/**
 * Fuel economy conversion: km/L, L/100km, MPG (US).
 * Handle zero input safely (return NaN, no crash).
 */
public final class FuelEconomyConverter {

    private static final double KM_PER_L_TO_MPG = 1 / 0.4251437075;
    private static final double L_PER_100KM_TO_MPG = 235.214583;

    private static final String KM_PER_L = "km/L";
    private static final String L_PER_100KM = "L/100km";
    private static final String MPG = "MPG";

    private FuelEconomyConverter() {}

    public static double convert(double value, String fromUnit, String toUnit) {
        if (fromUnit.equals(toUnit)) return value;
        if (value == 0 && (fromUnit.equals(KM_PER_L) || fromUnit.equals(MPG))) return Double.NaN;
        if (value == 0 && fromUnit.equals(L_PER_100KM)) return Double.POSITIVE_INFINITY;

        switch (fromUnit) {
            case KM_PER_L:
                return fromKmPerL(value, toUnit);
            case L_PER_100KM:
                return fromLPer100Km(value, toUnit);
            case MPG:
                return fromMpg(value, toUnit);
            default:
                return Double.NaN;
        }
    }

    private static double fromKmPerL(double kmPerL, String toUnit) {
        switch (toUnit) {
            case L_PER_100KM:
                return 100.0 / kmPerL;
            case MPG:
                return kmPerL * KM_PER_L_TO_MPG;
            default:
                return Double.NaN;
        }
    }

    private static double fromLPer100Km(double lPer100, String toUnit) {
        if (lPer100 == 0) return Double.NaN;
        switch (toUnit) {
            case KM_PER_L:
                return 100.0 / lPer100;
            case MPG:
                return L_PER_100KM_TO_MPG / lPer100;
            default:
                return Double.NaN;
        }
    }

    private static double fromMpg(double mpg, String toUnit) {
        if (mpg == 0) return Double.NaN;
        switch (toUnit) {
            case KM_PER_L:
                return mpg * 0.4251437075;
            case L_PER_100KM:
                return L_PER_100KM_TO_MPG / mpg;
            default:
                return Double.NaN;
        }
    }
}
