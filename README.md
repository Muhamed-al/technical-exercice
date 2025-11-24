# Shopping Cart Pricing Calculator

A Java application that calculates shopping cart totals based on client type and pricing rules.

## Overview

This application implements a shopping cart pricing system for an online product sales company. The system supports two types of clients (individual and professional) with different pricing rules based on client type and, for professional clients, annual revenue.

## Features

- **Two Client Types:**
  - **Individual Clients**: Identified by client ID, first name, and last name
  - **Professional Clients**: Identified by client ID, company name, optional intra-community VAT number, business registration number, and annual revenue

- **Product Types:**
  - High-end phone
  - Mid-range phone
  - Laptop

- **Pricing Rules:**
  - **Individual Clients:**
    - High-end phone: €1,500
    - Mid-range phone: €800
    - Laptop: €1,200

  - **Professional Clients (Revenue > €10M):**
    - High-end phone: €1,000
    - Mid-range phone: €550
    - Laptop: €900

  - **Professional Clients (Revenue ≤ €10M):**
    - High-end phone: €1,150
    - Mid-range phone: €600
    - Laptop: €1,000

## Architecture

The solution follows clean architecture principles with a focus on maintainability and extensibility:

- **Domain Models** (`model` package):
  - `Client` interface for polymorphism
  - `IndividualClient` and `ProfessionalClient` implementations
  - `Product` enum for product types
  - `CartItem` for product-quantity pairs
  - `ShoppingCart` for managing cart items

- **Service Layer** (`service` package):
  - `PricingService` for calculating cart totals
  - `PricingStrategy` interface for different pricing rules
  - `IndividualPricingStrategy` and `ProfessionalPricingStrategy` implementations

The design uses the **Strategy Pattern** to handle different pricing rules, making it easy to extend with new client types or pricing rules in the future.

## Building and Running

### Prerequisites
- Java 17 or higher
- Maven (or use the included Maven wrapper)

### Build
```bash
./mvnw clean install
```

### Run Tests
```bash
./mvnw test
```

All 60 tests pass, covering:
- Individual client pricing scenarios
- Professional client pricing (high and low revenue)
- Multiple quantities
- Edge cases (empty cart, null validation, boundary conditions)
- Model validation

## Example Usage

```java
// Individual client example
IndividualClient client = new IndividualClient("IND001", "John", "Doe");
ShoppingCart cart = new ShoppingCart(client);
cart.addItem(new CartItem(Product.HIGH_END_PHONE, 2));
cart.addItem(new CartItem(Product.LAPTOP, 1));

PricingService pricingService = new PricingService();
long total = pricingService.calculateTotal(cart);
// Total: (2 * 1500) + (1 * 1200) = 4200

// Professional client example (high revenue)
ProfessionalClient proClient = new ProfessionalClient("PRO001", "Tech Corp", 
    "FR12345678901", "RCS123456", 15_000_000);
ShoppingCart proCart = new ShoppingCart(proClient);
proCart.addItem(new CartItem(Product.HIGH_END_PHONE, 5));
proCart.addItem(new CartItem(Product.MID_RANGE_PHONE, 10));

PricingService service = new PricingService();
long proTotal = service.calculateTotal(proCart);
// Total: (5 * 1000) + (10 * 550) = 10500
```

## Code Quality

- Comprehensive test coverage (60 tests)
- Input validation with meaningful error messages
- Clean separation of concerns
- Extensible design using interfaces and strategy pattern
- Immutable domain models where appropriate
- JavaDoc documentation for public APIs

## Test Results

```
Tests run: 60, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

