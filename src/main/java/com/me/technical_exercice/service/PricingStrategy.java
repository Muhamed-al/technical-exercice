package com.me.technical_exercice.service;

import com.me.technical_exercice.model.Product;

/**
 * Strategy interface for calculating product prices based on client type.
 * This allows for different pricing rules to be applied to different client types.
 */
public interface PricingStrategy {

    long getPrice(Product product);
}

