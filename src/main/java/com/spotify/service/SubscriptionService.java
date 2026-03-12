package com.spotify.service;

import com.spotify.model.Subscription;
import com.spotify.model.User;

/**
 * Service to manage user subscriptions.
 * Demonstrates delegation and encapsulation.
 */
public class SubscriptionService {

    private final User user;

    public SubscriptionService(User user) {
        this.user = user;
    }

    /**
     * Returns all available subscription plans.
     */
    public Subscription[] getAvailablePlans() {
        return Subscription.values();
    }

    /**
     * Returns the user's current subscription.
     */
    public Subscription getCurrentPlan() {
        return user.getSubscription();
    }

    /**
     * Purchases / upgrades to a new subscription plan.
     * 
     * @param plan The desired subscription tier
     * @return true if changed, false if already on this plan
     */
    public boolean purchasePlan(Subscription plan) {
        if (user.getSubscription() == plan) {
            return false; // already on this plan
        }
        user.setSubscription(plan);
        return true;
    }

    /**
     * Cancels subscription — reverts to FREE.
     * 
     * @return true if cancelled, false if already on FREE
     */
    public boolean cancelSubscription() {
        if (user.getSubscription() == Subscription.FREE) {
            return false;
        }
        user.setSubscription(Subscription.FREE);
        return true;
    }

    /**
     * Checks if the user has a premium-level subscription (PREMIUM or FAMILY).
     */
    public boolean isPremiumUser() {
        Subscription sub = user.getSubscription();
        return sub == Subscription.PREMIUM || sub == Subscription.FAMILY;
    }

    /**
     * Prints a formatted comparison table of all plans.
     */
    public void printPlanComparison() {
        String CYAN = "\u001B[36m";
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String RED = "\u001B[31m";
        String BOLD = "\u001B[1m";
        String RESET = "\u001B[0m";

        String current = user.getSubscription().getDisplayName();

        System.out.println();
        System.out.println(BOLD + CYAN
                + "  ╔══════════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + CYAN
                + "  ║                         SUBSCRIPTION PLANS                                 ║" + RESET);
        System.out.println(BOLD + CYAN
                + "  ╠══════════════╦═════════════╦═══════════╦═════════════╦══════════════════════╣" + RESET);
        System.out.println(BOLD + CYAN
                + "  ║    Plan      ║    Price    ║   Skips   ║   Offline   ║       Ad-Free       ║" + RESET);
        System.out.println(BOLD + CYAN
                + "  ╠══════════════╬═════════════╬═══════════╬═════════════╬══════════════════════╣" + RESET);

        for (Subscription plan : Subscription.values()) {
            String marker = plan.getDisplayName().equals(current) ? " ◄ CURRENT" : "";
            String color = plan.getDisplayName().equals(current) ? GREEN : RESET;
            String skips = plan.hasUnlimitedSkips() ? "Unlimited" : plan.getMaxSkipsPerHour() + "/hour";
            String offline = plan.hasOfflineMode() ? (GREEN + "  ✓  Yes  " + RESET) : (RED + "  ✗  No   " + RESET);
            String adFree = plan.isAdFree() ? (GREEN + "     ✓  Yes         " + RESET)
                    : (RED + "     ✗  No          " + RESET);

            System.out.printf(
                    BOLD + CYAN + "  ║" + color + " %-12s " + BOLD + CYAN + "║" + color + " %-11s " + BOLD + CYAN + "║"
                            + color + " %-9s " + BOLD + CYAN + "║" + RESET + " %s " + BOLD + CYAN + "║" + RESET + " %s "
                            + BOLD + CYAN + "║" + RESET + YELLOW + "%s" + RESET + "%n",
                    plan.getDisplayName(), plan.getFormattedPrice(), skips, offline, adFree, marker);
        }
        System.out.println(BOLD + CYAN
                + "  ╚══════════════╩═════════════╩═══════════╩═════════════╩══════════════════════╝" + RESET);
        System.out.println();
    }
}
