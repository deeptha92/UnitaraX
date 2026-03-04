package com.quantumsparkconver.unitaraxapp;

/**
 * Temperature conversion using formulas (C, F, K).
 */
public final class TemperatureConverter {

    private static final String CELSIUS = "°C";
    private static final String FAHRENHEIT = "°F";
    private static final String KELVIN = "K";

    private TemperatureConverter() {}

    public static double convert(double value, String fromUnit, String toUnit) {
        if (fromUnit.equals(toUnit)) return value;

        double celsius = toCelsius(value, fromUnit);
        if (Double.isNaN(celsius)) return Double.NaN;

        return fromCelsius(celsius, toUnit);
    }

    private static double toCelsius(double value, String unit) {
        switch (unit) {
            case CELSIUS:
                return value;
            case FAHRENHEIT:
                return (value - 32) * 5.0 / 9.0;
            case KELVIN:
                return value - 273.15;
            default:
                return Double.NaN;
        }
    }

    private static double fromCelsius(double celsius, String unit) {
        switch (unit) {
            case CELSIUS:
                return celsius;
            case FAHRENHEIT:
                return (celsius * 9.0 / 5.0) + 32;
            case KELVIN:
                return celsius + 273.15;
            default:
                return Double.NaN;
        }
    }
}
