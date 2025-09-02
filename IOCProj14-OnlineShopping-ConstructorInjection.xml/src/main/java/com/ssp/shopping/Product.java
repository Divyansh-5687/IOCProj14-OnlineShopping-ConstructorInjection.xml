package com.ssp.shopping;

public class Product {
    private String productId;
    private String productName;
    private double price;

    // Constructor
    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public void displayProduct() {
        System.out.println("Product Details:");
        System.out.println("ID: " + productId + ", Name: " + productName + ", Price: $" + price);
    }
}
