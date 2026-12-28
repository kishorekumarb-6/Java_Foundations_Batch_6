package com.invoice.model;

public final class InvoiceLine {

    private String description;
    private int quantity;
    private double unitPrice;

    public InvoiceLine(String description, int quantity, double unitPrice) {
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getLineTotal() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return description + " (Quantity=" + quantity + ", Unit Price=" + unitPrice + ")";
    }
}