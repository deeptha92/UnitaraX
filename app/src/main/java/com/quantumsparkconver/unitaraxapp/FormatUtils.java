package com.quantumsparkconver.unitaraxapp;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Formatting and parsing helpers.
 * Up to 6 decimals, trim trailing zeros, no scientific notation for normal values.
 */
public final class FormatUtils {

    private static final int MAX_DECIMALS = 6;

    private FormatUtils() {}

    /**
     * Parse string to double. Returns Double.NaN for invalid/empty.
     */
    public static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return Double.NaN;
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /**
     * Format result for display: up to 6 decimals, trim trailing zeros.
     * NaN, Infinity, or divide-by-zero -> "—"
     */
    public static String formatResult(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return "—";

        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(MAX_DECIMALS, RoundingMode.HALF_UP);
        String formatted = bd.stripTrailingZeros().toPlainString();
        if (formatted.contains(".") && formatted.endsWith("0")) {
            formatted = formatted.replaceAll("0+$", "").replaceAll("\\.$", "");
        }
        return formatted;
    }

    /**
     * Format with symbol suffix for display.
     */
    public static String formatWithSymbol(double value, String symbol) {
        String num = formatResult(value);
        if (num.equals("—")) return num;
        return num + " " + symbol;
    }
}
