package com.me.technical_exercice.service;

import com.me.technical_exercice.model.Product;

/**
 * Pricing strategy for professional clients.
 * Prices vary based on annual revenue:
 * - Revenue > €10M: High-end phone €1000, Mid-range phone €550, Laptop €900
 * - Revenue ≤ €10M: High-end phone €1150, Mid-range phone €600, Laptop €1000
 */
public class ProfessionalPricingStrategy implements PricingStrategy {
    private static final long HIGH_REVENUE_HIGH_END_PHONE_PRICE = 1000;
    private static final long HIGH_REVENUE_MID_RANGE_PHONE_PRICE = 550;
    private static final long HIGH_REVENUE_LAPTOP_PRICE = 900;

    private static final long LOW_REVENUE_HIGH_END_PHONE_PRICE = 1150;
    private static final long LOW_REVENUE_MID_RANGE_PHONE_PRICE = 600;
    private static final long LOW_REVENUE_LAPTOP_PRICE = 1000;

    private final boolean isHighRevenue;

    public ProfessionalPricingStrategy(boolean isHighRevenue) {
        this.isHighRevenue = isHighRevenue;
    }

    @Override
    public long getPrice(Product product) {
        if (isHighRevenue) {
            return switch (product) {
                case HIGH_END_PHONE -> HIGH_REVENUE_HIGH_END_PHONE_PRICE;
                case MID_RANGE_PHONE -> HIGH_REVENUE_MID_RANGE_PHONE_PRICE;
                case LAPTOP -> HIGH_REVENUE_LAPTOP_PRICE;
            };
        } else {
            return switch (product) {
                case HIGH_END_PHONE -> LOW_REVENUE_HIGH_END_PHONE_PRICE;
                case MID_RANGE_PHONE -> LOW_REVENUE_MID_RANGE_PHONE_PRICE;
                case LAPTOP -> LOW_REVENUE_LAPTOP_PRICE;
            };
        }
    }
}

