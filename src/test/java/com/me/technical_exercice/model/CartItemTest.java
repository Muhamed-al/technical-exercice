package com.me.technical_exercice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {

    @Test
    void testValidCartItem() {
        CartItem item = new CartItem(Product.HIGH_END_PHONE, 2);

        assertEquals(Product.HIGH_END_PHONE, item.getProduct());
        assertEquals(2, item.getQuantity());
    }

    @Test
    void testNullProduct_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CartItem(null, 1);
        });
    }

    @Test
    void testZeroQuantity_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CartItem(Product.LAPTOP, 0);
        });
    }

    @Test
    void testNegativeQuantity_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CartItem(Product.MID_RANGE_PHONE, -1);
        });
    }
}

