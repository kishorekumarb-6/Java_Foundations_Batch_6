package com.invoice.app;

import com.invoice.model.Invoice;
import com.invoice.model.InvoiceLine;
import com.invoice.model.RetailInvoice;
import com.invoice.model.CorporateInvoice;

import com.invoice.util.InvoiceFormatter;

public class App {

    public static void main(String[] args) {

        // 1. String concatenation for 1000 items
        String concatenationText = "";

        long startTime = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            concatenationText = concatenationText + "Item " + i + " - Rs." + (i * 10) + "\n";
        }

        long endTime = System.nanoTime();
        long concatenationTime = endTime - startTime;


        // StringBuilder
        StringBuilder builder = new StringBuilder();
        startTime = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            builder.append("Item ")
                    .append(i)
                    .append(" - Rs.")
                    .append(i * 10)
                    .append("\n");
        }

        endTime = System.nanoTime();
        long builderTime = endTime - startTime;


        // StringBuffer
        StringBuffer buffer = new StringBuffer();
        startTime = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            buffer.append("Item ")
                    .append(i)
                    .append(" - Rs.")
                    .append(i * 10)
                    .append("\n");
        }

        endTime = System.nanoTime();
        long bufferTime = endTime - startTime;


        // Display timing comparison
        System.out.println("STRING COMPARISON");
        System.out.println("String concatenation: " + concatenationTime + " ns");
        System.out.println("StringBuilder: " + builderTime + " ns");
        System.out.println("StringBuffer: " + bufferTime + " ns");
        System.out.println("\nNumber of items: 1000");
        System.out.println("Concatenation characters: " + concatenationText.length());
        System.out.println("StringBuilder characters: " + builder.length());
        System.out.println("StringBuffer characters: " + buffer.length());


        // 2. Create an invoice
        InvoiceLine line = new InvoiceLine("Keyboard", 2, 750.00);
        Invoice invoice = new Invoice("Kishore", line);

        // 3. Demonstrate toString()
        System.out.println("\ntoString() DEMONSTRATION");
        System.out.println(invoice);
        System.out.println(line);

        // Final method demonstration
        invoice.printHeader();

        // Format invoice
        System.out.println("\nFORMATTED INVOICE");
        System.out.println(InvoiceFormatter.formatInvoice(invoice));

        // 4 and 5. Retail and Corporate invoices
        RetailInvoice retail = new RetailInvoice("Anu", new InvoiceLine("Mouse", 1, 500.00));
        CorporateInvoice corporate = new CorporateInvoice("ABC Company", new InvoiceLine("Laptop", 5, 45000.00));


        // Display different invoice formats
        InvoiceFormatter.printInvoiceFormat(retail);
        InvoiceFormatter.printInvoiceFormat(corporate);

    }
}