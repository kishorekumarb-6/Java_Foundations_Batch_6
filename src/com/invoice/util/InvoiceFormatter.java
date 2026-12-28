package com.invoice.util;

import com.invoice.model.Invoice;
import com.invoice.model.InvoiceLine;
import com.invoice.model.RetailInvoice;
import com.invoice.model.CorporateInvoice;

public class InvoiceFormatter {

    // Formatting invoice using String.format and Text Block
    public static String formatInvoice(Invoice invoice) {

        InvoiceLine line = invoice.getLine();
        String invoiceTemplate = """

                ====================== INVOICE ======================

                Invoice Number : %d
                Customer       : %s

                -------------------------------------------------------
                %-20s %5s %12s %12s
                %-20s %5d ₹%12.2f ₹%12.2f
                -------------------------------------------------------

                Subtotal       : ₹%.2f
                Tax (18%%)      : ₹%.2f
                Grand Total    : ₹%.2f

                =======================================================

                """;

        return String.format(invoiceTemplate, invoice.getInvoiceNumber(), invoice.getCustomerName(), "Item", "Qty", "Unit Price", "Total",
                line.getDescription(), line.getQuantity(), line.getUnitPrice(), line.getLineTotal(),
                invoice.getSubtotal(), invoice.getTaxAmount(), invoice.getTotal()
        );
    }


    // Different formats using instanceof pattern matching
    public static void printInvoiceFormat(Object value) {
        if (value instanceof RetailInvoice retailInvoice) {
            System.out.println("\n===== RETAIL INVOICE =====");
            retailInvoice.printHeader();
            System.out.println(formatInvoice(retailInvoice));
        }

        else if (value instanceof CorporateInvoice corporateInvoice) {
            System.out.println("\n===== CORPORATE INVOICE =====");
            corporateInvoice.printHeader();
            System.out.println(formatInvoice(corporateInvoice));
        }

        else {
            System.out.println("Unknown invoice type");
        }
    }
}