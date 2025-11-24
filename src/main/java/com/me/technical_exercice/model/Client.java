package com.me.technical_exercice.model;

/**
 * Base interface for all client types.
 * This allows for extensibility and polymorphism in pricing calculations.
 */
public interface Client {

    String getClientId();
}

