package com.ecommerce.shipping.enums;

/**
 * Enum representing delivery speed options available to customers.
 * <p>
 * <ul>
 *   <li>STANDARD: ₹10 base charge + calculated shipping charge</li>
 *   <li>EXPRESS: ₹10 base charge + ₹1.2 per kg extra + calculated shipping charge</li>
 * </ul>
 * </p>
 */
public enum DeliverySpeed {

    STANDARD(10.0, 0.0, "Standard Delivery"),
    EXPRESS(10.0, 1.2, "Express Delivery");

    private final double baseCharge;
    private final double extraChargePerKg;
    private final String displayName;

    DeliverySpeed(double baseCharge, double extraChargePerKg, String displayName) {
        this.baseCharge = baseCharge;
        this.extraChargePerKg = extraChargePerKg;
        this.displayName = displayName;
    }

    public double getBaseCharge() {
        return baseCharge;
    }

    public double getExtraChargePerKg() {
        return extraChargePerKg;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Parses a delivery speed from a case-insensitive string.
     *
     * @param value the string to parse
     * @return the matching DeliverySpeed
     * @throws IllegalArgumentException if the value does not match any delivery speed
     */
    public static DeliverySpeed fromString(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Delivery speed cannot be null or blank");
        }
        try {
            return DeliverySpeed.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid delivery speed: '" + value + "'. Supported values: STANDARD, EXPRESS");
        }
    }
}
