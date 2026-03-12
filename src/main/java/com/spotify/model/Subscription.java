package com.spotify.model;

/**
 * Enum representing subscription tiers.
 * Demonstrates the use of enums with fields, constructors, and behavior (OOP in
 * enums).
 * Each tier encapsulates its own pricing and feature set — a form of
 * polymorphism.
 */
public enum Subscription {

    FREE("Free", 0.0, 6, false, false, "Basic access with ads"),
    MINI("Mini", 49.0, 15, false, false, "Ad-supported, more skips"),
    PREMIUM("Premium", 119.0, -1, true, true, "Ad-free, offline, unlimited skips"),
    FAMILY("Family", 179.0, -1, true, true, "Premium for up to 6 accounts");

    private final String displayName;
    private final double pricePerMonth;
    private final int maxSkipsPerHour; // -1 = unlimited
    private final boolean offlineMode;
    private final boolean adFree;
    private final String description;

    Subscription(String displayName, double pricePerMonth, int maxSkipsPerHour,
            boolean offlineMode, boolean adFree, String description) {
        this.displayName = displayName;
        this.pricePerMonth = pricePerMonth;
        this.maxSkipsPerHour = maxSkipsPerHour;
        this.offlineMode = offlineMode;
        this.adFree = adFree;
        this.description = description;
    }

    // --- Getters ---
    public String getDisplayName() {
        return displayName;
    }

    public double getPricePerMonth() {
        return pricePerMonth;
    }

    public int getMaxSkipsPerHour() {
        return maxSkipsPerHour;
    }

    public boolean hasOfflineMode() {
        return offlineMode;
    }

    public boolean isAdFree() {
        return adFree;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Checks if this plan allows unlimited skips.
     */
    public boolean hasUnlimitedSkips() {
        return maxSkipsPerHour == -1;
    }

    /**
     * Returns formatted price string.
     */
    public String getFormattedPrice() {
        if (pricePerMonth == 0)
            return "Free";
        return String.format("₹%.0f/month", pricePerMonth);
    }
}
