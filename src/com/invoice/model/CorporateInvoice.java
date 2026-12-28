package com.invoice.model;

public class CorporateInvoice extends Invoice {
    public CorporateInvoice(String customerName, InvoiceLine line) {
        super(customerName, line);
    }
}