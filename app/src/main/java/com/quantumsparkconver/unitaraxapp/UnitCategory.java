package com.quantumsparkconver.unitaraxapp;

/**
 * Data model for a unit conversion category.
 */
public class UnitCategory {
    private final String title;
    private final int iconResId;
    private final String categoryKey;

    public UnitCategory(String title, int iconResId, String categoryKey) {
        this.title = title;
        this.iconResId = iconResId;
        this.categoryKey = categoryKey;
    }

    public String getTitle() {
        return title;
    }

    public int getIconResId() {
        return iconResId;
    }

    public String getCategoryKey() {
        return categoryKey;
    }
}
