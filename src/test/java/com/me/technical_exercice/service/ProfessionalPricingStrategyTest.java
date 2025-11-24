package com.me.technical_exercice.service;

import com.me.technical_exercice.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProfessionalPricingStrategyTest {

    @Test
    void testHighRevenue_HighEndPhonePrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(true);
        assertEquals(1000, strategy.getPrice(Product.HIGH_END_PHONE));
    }

    @Test
    void testHighRevenue_MidRangePhonePrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(true);
        assertEquals(550, strategy.getPrice(Product.MID_RANGE_PHONE));
    }

    @Test
    void testHighRevenue_LaptopPrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(true);
        assertEquals(900, strategy.getPrice(Product.LAPTOP));
    }

    @Test
    void testLowRevenue_HighEndPhonePrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(false);
        assertEquals(1150, strategy.getPrice(Product.HIGH_END_PHONE));
    }

    @Test
    void testLowRevenue_MidRangePhonePrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(false);
        assertEquals(600, strategy.getPrice(Product.MID_RANGE_PHONE));
    }

    @Test
    void testLowRevenue_LaptopPrice() {
        ProfessionalPricingStrategy strategy = new ProfessionalPricingStrategy(false);
        assertEquals(1000, strategy.getPrice(Product.LAPTOP));
    }
}

