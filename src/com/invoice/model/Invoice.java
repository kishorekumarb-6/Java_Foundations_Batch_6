package com.invoice.model;

public class Invoice {

    // Static counter
    private static int invoiceCounter;

    // Final tax rate
    private static final double TAX_RATE = 0.18;

    // Final invoice number
    private final int invoiceNumber;
    private String customerName;
    private InvoiceLine line;


    // Static initializer block
    static {
        invoiceCounter = 1000;
    }


    // Constructor
    public Invoice(String customerName, InvoiceLine line) {
        invoiceCounter++;
        invoiceNumber = invoiceCounter;
        this.customerName = customerName;
        this.line = line;
    }


    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public InvoiceLine getLine() {
        return line;
    }


    public double getSubtotal() {
        return line.getLineTotal();
    }

    public double getTaxAmount() {
        return getSubtotal() * TAX_RATE;
    }

    public double getTotal() {
        return getSubtotal() + getTaxAmount();
    }


    // Final method
    public final void printHeader() {
        System.out.println("Invoice Number: " + invoiceNumber);
    }


    // toString method
    @Override
    public String toString() {
        return "Invoice{number=" + invoiceNumber + ", customer='" + customerName + "', line=" + line + ", total=" + getTotal() + "}";
    }
}