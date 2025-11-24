package com.me.technical_exercice.service;

import com.me.technical_exercice.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    private PricingService pricingService;

    @BeforeEach
    void setUp() {
        pricingService = new PricingService();
    }

    @Test
    void testIndividualClient_SingleHighEndPhone() {
        // Given
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1500, total);
    }

    @Test
    void testIndividualClient_SingleMidRangePhone() {
        // Given
        IndividualClient client = new IndividualClient("IND002", "Jane", "Smith");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(800, total);
    }

    @Test
    void testIndividualClient_SingleLaptop() {
        // Given
        IndividualClient client = new IndividualClient("IND003", "Bob", "Johnson");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1200, total);
    }

    @Test
    void testIndividualClient_AllProducts() {
        // Given
        IndividualClient client = new IndividualClient("IND004", "Alice", "Williams");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(3500, total); // 1500 + 800 + 1200
    }

    @Test
    void testIndividualClient_MultipleQuantities() {
        // Given
        IndividualClient client = new IndividualClient("IND005", "Charlie", "Brown");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 2));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 3));
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(6600, total); // (2 * 1500) + (3 * 800) + (1 * 1200) = 3000 + 2400 + 1200
    }

    @Test
    void testProfessionalClient_HighRevenue_SingleHighEndPhone() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "FR12345678901",
                "RCS123456", 15_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1000, total);
    }

    @Test
    void testProfessionalClient_HighRevenue_SingleMidRangePhone() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO002", "Big Company", null,
                "RCS789012", 20_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(550, total);
    }

    @Test
    void testProfessionalClient_HighRevenue_SingleLaptop() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO003", "Enterprise Inc", "DE98765432109",
                "RCS345678", 12_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(900, total);
    }

    @Test
    void testProfessionalClient_HighRevenue_AllProducts() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO004", "Mega Corp", "IT12345678901",
                "RCS111222", 25_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(2450, total); // 1000 + 550 + 900
    }

    @Test
    void testProfessionalClient_HighRevenue_MultipleQuantities() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO005", "Large Business", "ES12345678901",
                "RCS999888", 30_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 5));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 10));
        cart.addItem(new CartItem(Product.LAPTOP, 3));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(13200, total); // (5 * 1000) + (10 * 550) + (3 * 900) = 5000 + 5500 + 2700
    }

    @Test
    void testProfessionalClient_LowRevenue_SingleHighEndPhone() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO006", "Small Business", "FR98765432109",
                "RCS444555", 5_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1150, total);
    }

    @Test
    void testProfessionalClient_LowRevenue_SingleMidRangePhone() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO007", "Medium Corp", null,
                "RCS666777", 8_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(600, total);
    }

    @Test
    void testProfessionalClient_LowRevenue_SingleLaptop() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO008", "Startup Ltd", "DE11122233344",
                "RCS123789", 3_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1000, total);
    }

    @Test
    void testProfessionalClient_LowRevenue_AllProducts() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO009", "Growing Business", "IT98765432109",
                "RCS555666", 7_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 1));
        cart.addItem(new CartItem(Product.LAPTOP, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(2750, total); // 1150 + 600 + 1000
    }

    @Test
    void testProfessionalClient_LowRevenue_MultipleQuantities() {
        // Given
        ProfessionalClient client = new ProfessionalClient("PRO010", "Local Business", "ES98765432109",
                "RCS777888", 9_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 3));
        cart.addItem(new CartItem(Product.MID_RANGE_PHONE, 5));
        cart.addItem(new CartItem(Product.LAPTOP, 2));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(8450, total); // (3 * 1150) + (5 * 600) + (2 * 1000) = 3450 + 3000 + 2000
    }

    @Test
    void testProfessionalClient_Exactly10Million_ShouldUseLowRevenuePricing() {
        // Given: Revenue exactly at 10M should use low revenue pricing (≤ 10M)
        ProfessionalClient client = new ProfessionalClient("PRO011", "Borderline Corp", "FR55566677788",
                "RCS111333", 10_000_000);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1150, total); // Should use low revenue pricing
    }

    @Test
    void testProfessionalClient_JustOver10Million_ShouldUseHighRevenuePricing() {
        // Given: Revenue just over 10M should use high revenue pricing (> 10M)
        ProfessionalClient client = new ProfessionalClient("PRO012", "Big Corp", "DE44455566677",
                "RCS222444", 10_000_001);
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 1));

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(1000, total); // Should use high revenue pricing
    }

    @Test
    void testEmptyCart_ShouldReturnZero() {
        // Given
        IndividualClient client = new IndividualClient("IND006", "Test", "User");
        ShoppingCart cart = new ShoppingCart(client);

        // When
        long total = pricingService.calculateTotal(cart);

        // Then
        assertEquals(0, total);
    }

    @Test
    void testNullCart_ShouldThrowException() {
        // When/Then
        assertThrows(IllegalArgumentException.class, () -> {
            pricingService.calculateTotal(null);
        });
    }
}

