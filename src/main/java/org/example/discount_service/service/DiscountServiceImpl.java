package org.example.discount_service.service;

import org.example.discount_service.model.DiscountRequest;
import org.example.discount_service.model.DiscountRequest;
import org.springframework.stereotype.Service;

/**
 * Implementation of DiscountService containing the business rules.
 * WHY:
 * - All discount rules are centralized here for maintainability.
 * - @Service tells Spring to manage this class as a service bean.
 * Business rules:
 * 1. VIP customers get 10% off.
 * 2. Products containing the word "Shoes" get 20% off.
 */
@Service
public class DiscountServiceImpl implements DiscountService {

    @Override
    public double calculateDiscount(DiscountRequest request) {
        double price = request.getPrice();
        double discount = 0.0;

        if (request.isVip()) {
            discount += 0.10; // 10% off for VIP
        }

        if (request.getProductName() != null &&
                request.getProductName().toLowerCase().contains("shoes")) {
            discount += 0.20; // 20% off for shoes
        }

        // Apply discount to original price
        return price - (price * discount);
    }
}

