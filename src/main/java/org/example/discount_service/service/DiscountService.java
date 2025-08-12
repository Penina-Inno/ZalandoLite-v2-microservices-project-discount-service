package org.example.discount_service.service;

import org.example.discount_service.model.DiscountRequest;

/**
 * Service interface for discount calculation logic.
 * WHY:
 * - Defining an interface allows different implementations if business rules change.
 * - Improves testability (we can mock this in unit tests).
 * - Keeps the controller unaware of implementation details.
 */
public interface DiscountService {
    double calculateDiscount(DiscountRequest request);
}
