package com.quantumsparkconver.unitaraxapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Maps category key to title, units, and conversion type.
 */
public class CategoryRegistry {

    private static final Map<String, CategoryInfo> REGISTRY = new HashMap<>();

    static {
        // AREA (base m²)
        REGISTRY.put(CategoryKey.AREA, new CategoryInfo("Area", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Square millimeter", "mm²", 1e-6),
                new UnitItem("Square centimeter", "cm²", 1e-4),
                new UnitItem("Square meter", "m²", 1),
                new UnitItem("Square kilometer", "km²", 1e6),
                new UnitItem("Square inch", "in²", 0.00064516),
                new UnitItem("Square foot", "ft²", 0.09290304),
                new UnitItem("Square yard", "yd²", 0.83612736),
                new UnitItem("Acre", "ac", 4046.8564224),
                new UnitItem("Hectare", "ha", 10000)
        )));

        // LENGTH (base m)
        REGISTRY.put(CategoryKey.LENGTH, new CategoryInfo("Length", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Millimeter", "mm", 0.001),
                new UnitItem("Centimeter", "cm", 0.01),
                new UnitItem("Meter", "m", 1),
                new UnitItem("Kilometer", "km", 1000),
                new UnitItem("Inch", "in", 0.0254),
                new UnitItem("Foot", "ft", 0.3048),
                new UnitItem("Yard", "yd", 0.9144),
                new UnitItem("Mile", "mi", 1609.344)
        )));

        // WEIGHT (base kg)
        REGISTRY.put(CategoryKey.WEIGHT, new CategoryInfo("Weight", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Milligram", "mg", 1e-6),
                new UnitItem("Gram", "g", 0.001),
                new UnitItem("Kilogram", "kg", 1),
                new UnitItem("Tonne", "t", 1000),
                new UnitItem("Ounce", "oz", 0.028349523125),
                new UnitItem("Pound", "lb", 0.45359237)
        )));

        // VOLUME (base L)
        REGISTRY.put(CategoryKey.VOLUME, new CategoryInfo("Volume", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Milliliter", "mL", 0.001),
                new UnitItem("Liter", "L", 1),
                new UnitItem("Cubic meter", "m³", 1000),
                new UnitItem("Teaspoon", "tsp", 0.00492892159375),
                new UnitItem("Tablespoon", "tbsp", 0.01478676478125),
                new UnitItem("Cup (US)", "cup", 0.2365882365),
                new UnitItem("Pint (US)", "pt", 0.473176473),
                new UnitItem("Quart (US)", "qt", 0.946352946),
                new UnitItem("Gallon (US)", "gal", 3.785411784)
        )));

        // TIME (base second)
        REGISTRY.put(CategoryKey.TIME, new CategoryInfo("Time", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Millisecond", "ms", 0.001),
                new UnitItem("Second", "s", 1),
                new UnitItem("Minute", "min", 60),
                new UnitItem("Hour", "h", 3600),
                new UnitItem("Day", "d", 86400),
                new UnitItem("Week", "wk", 604800)
        )));

        // SPEED (base m/s)
        REGISTRY.put(CategoryKey.SPEED, new CategoryInfo("Speed", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Meter per second", "m/s", 1),
                new UnitItem("Kilometer per hour", "km/h", 0.2777777778),
                new UnitItem("Miles per hour", "mph", 0.44704),
                new UnitItem("Knot", "kn", 0.5144444444)
        )));

        // PRESSURE (base Pa)
        REGISTRY.put(CategoryKey.PRESSURE, new CategoryInfo("Pressure", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Pascal", "Pa", 1),
                new UnitItem("Kilopascal", "kPa", 1000),
                new UnitItem("Bar", "bar", 100000),
                new UnitItem("PSI", "psi", 6894.757293168),
                new UnitItem("Atmosphere", "atm", 101325),
                new UnitItem("Torr", "torr", 133.3223684211)
        )));

        // POWER (base W)
        REGISTRY.put(CategoryKey.POWER, new CategoryInfo("Power", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Watt", "W", 1),
                new UnitItem("Kilowatt", "kW", 1000),
                new UnitItem("Megawatt", "MW", 1000000),
                new UnitItem("Horsepower", "hp", 745.6998715823)
        )));

        // DATA (base B) - decimal and binary
        REGISTRY.put(CategoryKey.DATA, new CategoryInfo("Data", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Byte", "B", 1),
                new UnitItem("Kilobyte", "KB", 1000),
                new UnitItem("Megabyte", "MB", 1000000),
                new UnitItem("Gigabyte", "GB", 1000000000),
                new UnitItem("Terabyte", "TB", 1e12),
                new UnitItem("Kibibyte", "KiB", 1024),
                new UnitItem("Mebibyte", "MiB", 1048576),
                new UnitItem("Gibibyte", "GiB", 1073741824),
                new UnitItem("Tebibyte", "TiB", 1099511627776.0)
        )));

        // TEMPERATURE
        REGISTRY.put(CategoryKey.TEMPERATURE, new CategoryInfo("Temperature", ConversionType.TEMP, Arrays.asList(
                new UnitItem("Celsius", "°C", 0),
                new UnitItem("Fahrenheit", "°F", 0),
                new UnitItem("Kelvin", "K", 0)
        )));

        // FUEL ECONOMY (km/L, L/100km, MPG US)
        REGISTRY.put(CategoryKey.MILEAGE, new CategoryInfo("Fuel Economy", ConversionType.FUEL, Arrays.asList(
                new UnitItem("Kilometer per liter", "km/L", 0),
                new UnitItem("Liter per 100 km", "L/100km", 0),
                new UnitItem("MPG (US)", "MPG", 0)
        )));

        // ENERGY (base J) - fully offline, formula-based
        REGISTRY.put(CategoryKey.ENERGY, new CategoryInfo("Energy", ConversionType.LINEAR, Arrays.asList(
                new UnitItem("Joule", "J", 1),
                new UnitItem("Kilojoule", "kJ", 1000),
                new UnitItem("Watt-hour", "Wh", 3600),
                new UnitItem("Kilowatt-hour", "kWh", 3600000),
                new UnitItem("Calorie", "cal", 4.184),
                new UnitItem("Kilocalorie", "kcal", 4184),
                new UnitItem("British thermal unit", "Btu", 1055.06)
        )));
    }

    public static CategoryInfo get(String categoryKey) {
        return REGISTRY.get(categoryKey);
    }

    public static String getTitle(String categoryKey) {
        CategoryInfo info = REGISTRY.get(categoryKey);
        return info != null ? info.title : categoryKey;
    }

    public static ConversionType getConversionType(String categoryKey) {
        CategoryInfo info = REGISTRY.get(categoryKey);
        return info != null ? info.conversionType : ConversionType.LINEAR;
    }

    public static List<UnitItem> getUnits(String categoryKey) {
        CategoryInfo info = REGISTRY.get(categoryKey);
        return info != null ? new ArrayList<>(info.units) : Collections.emptyList();
    }

    public static class CategoryInfo {
        public final String title;
        public final ConversionType conversionType;
        public final List<UnitItem> units;

        CategoryInfo(String title, ConversionType conversionType, List<UnitItem> units) {
            this.title = title;
            this.conversionType = conversionType;
            this.units = units;
        }
    }
}
