package org.example.discount_service.controller;

import org.example.discount_service.model.DiscountRequest;
import org.example.discount_service.service.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller that handles incoming HTTP requests for discount calculation.
 * WHY:
 * - Keeps the API endpoint separate from business logic (separation of concerns).
 * - Uses @RestController to automatically serialize return values as JSON.
 * - Delegates the discount calculation to DiscountService.
 */
@RestController
@RequestMapping("/discounts")
public class DiscountController {

    private final DiscountService discountService;

    @Autowired
    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    /**
     * Endpoint to calculate the final price after discount.
     * POST http://localhost:8590/discounts/calculate
     * Body: {
     *   "productName": "Running Shoes",
     *   "price": 100,
     *   "vip": true
     * }
     */
    @PostMapping("/calculate")
    public double calculateDiscount(@RequestBody DiscountRequest request) {
        return discountService.calculateDiscount(request);
    }
}

