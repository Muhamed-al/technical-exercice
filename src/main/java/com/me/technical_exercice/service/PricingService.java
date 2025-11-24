package com.me.technical_exercice.service;

import com.me.technical_exercice.model.CartItem;
import com.me.technical_exercice.model.Client;
import com.me.technical_exercice.model.IndividualClient;
import com.me.technical_exercice.model.ProfessionalClient;
import com.me.technical_exercice.model.ShoppingCart;

/**
 * Service responsible for calculating shopping cart totals based on client type and pricing rules.
 */
public class PricingService {
    private final PricingStrategyFactory pricingStrategyFactory;

    public PricingService() {
        this.pricingStrategyFactory = new PricingStrategyFactory();
    }


    public long calculateTotal(ShoppingCart cart) {
        if (cart == null) {
            throw new IllegalArgumentException("Shopping cart cannot be null");
        }

        Client client = cart.getClient();
        PricingStrategy pricingStrategy = pricingStrategyFactory.createStrategy(client);

        return cart.getItems().stream()
                .mapToLong(item -> calculateItemTotal(item, pricingStrategy))
                .sum();
    }

    /**
     * Calculates the total cost for a single cart item.
     *
     * @param item the cart item
     * @param pricingStrategy the pricing strategy to use
     * @return the total cost for this item (price * quantity)
     */
    private long calculateItemTotal(CartItem item, PricingStrategy pricingStrategy) {
        long unitPrice = pricingStrategy.getPrice(item.getProduct());
        return unitPrice * item.getQuantity();
    }

    /**
     * Factory for creating appropriate pricing strategies based on client type.
     */
    private static class PricingStrategyFactory {
        PricingStrategy createStrategy(Client client) {
            if (client instanceof IndividualClient) {
                return new IndividualPricingStrategy();
            } else if (client instanceof ProfessionalClient professionalClient) {
                return new ProfessionalPricingStrategy(professionalClient.isHighRevenueClient());
            } else {
                throw new IllegalArgumentException("Unknown client type: " + client.getClass());
            }
        }
    }
}

