package com.me.technical_exercice.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Represents a professional client (business).
 */
public class ProfessionalClient implements Client {
    private final String clientId;
    private final String companyName;
    private final Optional<String> intraCommunityVatNumber;
    private final String businessRegistrationNumber;
    private final long annualRevenue; // in euros

    public ProfessionalClient(String clientId, String companyName, String intraCommunityVatNumber,
                              String businessRegistrationNumber, long annualRevenue) {
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Client ID cannot be null or blank");
        }
        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException("Company name cannot be null or blank");
        }
        if (businessRegistrationNumber == null || businessRegistrationNumber.isBlank()) {
            throw new IllegalArgumentException("Business registration number cannot be null or blank");
        }
        if (annualRevenue < 0) {
            throw new IllegalArgumentException("Annual revenue cannot be negative");
        }
        this.clientId = clientId;
        this.companyName = companyName;
        this.intraCommunityVatNumber = Optional.ofNullable(intraCommunityVatNumber)
                .filter(s -> !s.isBlank());
        this.businessRegistrationNumber = businessRegistrationNumber;
        this.annualRevenue = annualRevenue;
    }

    @Override
    public String getClientId() {
        return clientId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Optional<String> getIntraCommunityVatNumber() {
        return intraCommunityVatNumber;
    }

    public String getBusinessRegistrationNumber() {
        return businessRegistrationNumber;
    }

    public long getAnnualRevenue() {
        return annualRevenue;
    }

    /**
     * Checks if the client has annual revenue greater than 10 million euros.
     *
     * @return true if revenue > 10,000,000 euros
     */
    public boolean isHighRevenueClient() {
        return annualRevenue > 10_000_000;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProfessionalClient that = (ProfessionalClient) o;
        return Objects.equals(clientId, that.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId);
    }

    @Override
    public String toString() {
        return "ProfessionalClient{" +
                "clientId='" + clientId + '\'' +
                ", companyName='" + companyName + '\'' +
                ", intraCommunityVatNumber=" + intraCommunityVatNumber.orElse("N/A") +
                ", businessRegistrationNumber='" + businessRegistrationNumber + '\'' +
                ", annualRevenue=" + annualRevenue +
                '}';
    }
}

