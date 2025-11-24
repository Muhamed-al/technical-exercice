package com.me.technical_exercice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProfessionalClientTest {

    @Test
    void testValidProfessionalClient_WithVatNumber() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "FR12345678901",
                "RCS123456", 5_000_000);

        assertEquals("PRO001", client.getClientId());
        assertEquals("Tech Corp", client.getCompanyName());
        assertTrue(client.getIntraCommunityVatNumber().isPresent());
        assertEquals("FR12345678901", client.getIntraCommunityVatNumber().get());
        assertEquals("RCS123456", client.getBusinessRegistrationNumber());
        assertEquals(5_000_000, client.getAnnualRevenue());
        assertFalse(client.isHighRevenueClient());
    }

    @Test
    void testValidProfessionalClient_WithoutVatNumber() {
        ProfessionalClient client = new ProfessionalClient("PRO002", "Small Business", null,
                "RCS789012", 3_000_000);

        assertEquals("PRO002", client.getClientId());
        assertFalse(client.getIntraCommunityVatNumber().isPresent());
        assertFalse(client.isHighRevenueClient());
    }

    @Test
    void testHighRevenueClient() {
        ProfessionalClient client = new ProfessionalClient("PRO003", "Big Corp", "DE98765432109",
                "RCS345678", 15_000_000);

        assertTrue(client.isHighRevenueClient());
    }

    @Test
    void testLowRevenueClient() {
        ProfessionalClient client = new ProfessionalClient("PRO004", "Small Corp", "IT12345678901",
                "RCS111222", 5_000_000);

        assertFalse(client.isHighRevenueClient());
    }

    @Test
    void testRevenueExactly10Million_ShouldBeLowRevenue() {
        ProfessionalClient client = new ProfessionalClient("PRO005", "Borderline Corp", "ES12345678901",
                "RCS999888", 10_000_000);

        assertFalse(client.isHighRevenueClient());
    }

    @Test
    void testRevenueJustOver10Million_ShouldBeHighRevenue() {
        ProfessionalClient client = new ProfessionalClient("PRO006", "Big Corp", "FR98765432109",
                "RCS444555", 10_000_001);

        assertTrue(client.isHighRevenueClient());
    }

    @Test
    void testNullClientId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient(null, "Tech Corp", "FR12345678901", "RCS123456", 5_000_000);
        });
    }

    @Test
    void testBlankClientId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("", "Tech Corp", "FR12345678901", "RCS123456", 5_000_000);
        });
    }

    @Test
    void testNullCompanyName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("PRO001", null, "FR12345678901", "RCS123456", 5_000_000);
        });
    }

    @Test
    void testBlankCompanyName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("PRO001", "   ", "FR12345678901", "RCS123456", 5_000_000);
        });
    }

    @Test
    void testNullBusinessRegistrationNumber_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("PRO001", "Tech Corp", "FR12345678901", null, 5_000_000);
        });
    }

    @Test
    void testBlankBusinessRegistrationNumber_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("PRO001", "Tech Corp", "FR12345678901", "", 5_000_000);
        });
    }

    @Test
    void testNegativeAnnualRevenue_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessionalClient("PRO001", "Tech Corp", "FR12345678901", "RCS123456", -1);
        });
    }

    @Test
    void testBlankVatNumber_ShouldBeTreatedAsNull() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "   ",
                "RCS123456", 5_000_000);

        assertFalse(client.getIntraCommunityVatNumber().isPresent());
    }
}

