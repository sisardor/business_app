package com.landscaping.service;

import org.springframework.stereotype.Component;

@Component
public class PricingService {

    public double calculateEstimate(String serviceType, int propertySize) {

        return switch (serviceType) {
            case "LAWN_MOWING" -> propertySize * 0.03;
            case "SNOW_REMOVAL" -> propertySize * 0.05;
            case "GARDEN_CLEANUP" -> 120.0;
            default -> 0.0;
        };
    }
}
