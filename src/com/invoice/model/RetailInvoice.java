package com.invoice.model;

public class RetailInvoice extends Invoice {
    public RetailInvoice(String customerName, InvoiceLine line) {
        super(customerName, line);
    }
}