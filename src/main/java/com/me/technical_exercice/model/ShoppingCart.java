package com.me.technical_exercice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a shopping cart containing items for a specific client.
 */
public class ShoppingCart {
    private final Client client;
    private final List<CartItem> items;

    public ShoppingCart(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        this.client = client;
        this.items = new ArrayList<>();
    }

    public Client getClient() {
        return client;
    }

    /**
     * Adds an item to the shopping cart.
     *
     * @param item the cart item to add
     */
    public void addItem(CartItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Cart item cannot be null");
        }
        items.add(item);
    }

    /**
     * Returns an unmodifiable view of the cart items.
     *
     * @return list of cart items
     */
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShoppingCart that = (ShoppingCart) o;
        return Objects.equals(client, that.client) && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, items);
    }

    @Override
    public String toString() {
        return "ShoppingCart{" +
                "client=" + client +
                ", items=" + items +
                '}';
    }
}

