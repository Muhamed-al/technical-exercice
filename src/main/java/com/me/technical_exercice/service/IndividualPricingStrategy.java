package com.me.technical_exercice.service;

import com.me.technical_exercice.model.Product;

/**
 * Pricing strategy for individual clients.
 * Prices:
 * - High-end phone: €1500
 * - Mid-range phone: €800
 * - Laptop: €1200
 */
public class IndividualPricingStrategy implements PricingStrategy {
    private static final long HIGH_END_PHONE_PRICE = 1500;
    private static final long MID_RANGE_PHONE_PRICE = 800;
    private static final long LAPTOP_PRICE = 1200;

    @Override
    public long getPrice(Product product) {
        return switch (product) {
            case HIGH_END_PHONE -> HIGH_END_PHONE_PRICE;
            case MID_RANGE_PHONE -> MID_RANGE_PHONE_PRICE;
            case LAPTOP -> LAPTOP_PRICE;
        };
    }
}

