package org.example.discount_service.model;

/**
 * Represents the incoming request data for discount calculation.
 * WHY:
 * - We store request parameters (product name, price, VIP status) in a single object.
 * - Using a model keeps the controller code cleaner and makes it easier to maintain.
 * - No persistence is needed, so this is NOT a JPA entity — just a plain Java object (POJO).
 */
public class DiscountRequest {

    private String productName;
    private double price;
    private boolean isVip;

    public DiscountRequest() {
    }

    public DiscountRequest(String productName, double price, boolean isVip) {
        this.productName = productName;
        this.price = price;
        this.isVip = isVip;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isVip() {
        return isVip;
    }

    public void setVip(boolean vip) {
        isVip = vip;
    }
}
