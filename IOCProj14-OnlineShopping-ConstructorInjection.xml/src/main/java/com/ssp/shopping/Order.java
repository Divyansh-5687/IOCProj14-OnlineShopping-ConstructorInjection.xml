package com.ssp.shopping;

public class Order {
    private String orderId;
    private int quantity;
    private Product product;  // HAS-A Product

    // Constructor
    public Order(String orderId, int quantity, Product product) {
        this.orderId = orderId;
        this.quantity = quantity;
        this.product = product;
    }

    public void displayOrder() {
        System.out.println("\nOrder Details:");
        System.out.println("Order ID: " + orderId + ", Quantity: " + quantity);
        product.displayProduct();
    }
}
