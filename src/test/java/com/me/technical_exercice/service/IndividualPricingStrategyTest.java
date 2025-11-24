package com.me.technical_exercice.service;

import com.me.technical_exercice.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IndividualPricingStrategyTest {

    private final IndividualPricingStrategy strategy = new IndividualPricingStrategy();

    @Test
    void testHighEndPhonePrice() {
        assertEquals(1500, strategy.getPrice(Product.HIGH_END_PHONE));
    }

    @Test
    void testMidRangePhonePrice() {
        assertEquals(800, strategy.getPrice(Product.MID_RANGE_PHONE));
    }

    @Test
    void testLaptopPrice() {
        assertEquals(1200, strategy.getPrice(Product.LAPTOP));
    }
}

