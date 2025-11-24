package com.me.technical_exercice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testValidShoppingCart() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);

        assertEquals(client, cart.getClient());
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void testAddItem() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        CartItem item = new CartItem(Product.HIGH_END_PHONE, 1);

        cart.addItem(item);

        assertEquals(1, cart.getItems().size());
        assertEquals(item, cart.getItems().get(0));
    }

    @Test
    void testAddMultipleItems() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        CartItem item1 = new CartItem(Product.HIGH_END_PHONE, 1);
        CartItem item2 = new CartItem(Product.LAPTOP, 2);

        cart.addItem(item1);
        cart.addItem(item2);

        assertEquals(2, cart.getItems().size());
    }

    @Test
    void testGetItems_ShouldReturnUnmodifiableList() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        assertThrows(UnsupportedOperationException.class, () -> {
            cart.getItems().add(new CartItem(Product.LAPTOP, 1));
        });
    }

    @Test
    void testNullClient_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ShoppingCart(null);
        });
    }

    @Test
    void testNullItem_ShouldThrowException() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);

        assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem(null);
        });
    }
}

