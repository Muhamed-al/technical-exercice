package com.me.technical_exercice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IndividualClientTest {

    @Test
    void testValidIndividualClient() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");

        assertEquals("IND001", client.getClientId());
        assertEquals("John", client.getFirstName());
        assertEquals("Doe", client.getLastName());
    }

    @Test
    void testNullClientId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient(null, "John", "Doe");
        });
    }

    @Test
    void testBlankClientId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient("", "John", "Doe");
        });
    }

    @Test
    void testNullFirstName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient("IND001", null, "Doe");
        });
    }

    @Test
    void testBlankFirstName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient("IND001", "   ", "Doe");
        });
    }

    @Test
    void testNullLastName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient("IND001", "John", null);
        });
    }

    @Test
    void testBlankLastName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IndividualClient("IND001", "John", "");
        });
    }
}

