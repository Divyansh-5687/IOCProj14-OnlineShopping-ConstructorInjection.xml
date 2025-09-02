package com.ssp.shopping;

public class Customer {
    private String customerName;
    private String email;
    private Order order;  // HAS-A Order

    // Constructor
    public Customer(String customerName, String email, Order order) {
        this.customerName = customerName;
        this.email = email;
        this.order = order;
    }

    public void displayCustomer() {
        System.out.println("\nCustomer Details:");
        System.out.println("Name: " + customerName + ", Email: " + email);
        order.displayOrder();
    }
}
