package org.example.discount_service.controller;

import org.example.discount_service.model.DiscountRequest;
import org.example.discount_service.service.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller to expose discount calculation endpoint.
 *
 * WHY:
 * - Handles HTTP requests and delegates discount logic to the service layer.
 * - Keeps controller logic thin (only request/response mapping).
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

