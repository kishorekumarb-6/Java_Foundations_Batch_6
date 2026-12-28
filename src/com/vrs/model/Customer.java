package com.vrs.model;

public class Customer {
    private int customerId;
    private String name;
    public Customer(int customerId, String name) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name required");
        }

        this.customerId = customerId;
        this.name = name.trim();
    }
    public int getCustomerId() {
        return customerId;
    }
    public String getName() {
        return name;
    }
}

