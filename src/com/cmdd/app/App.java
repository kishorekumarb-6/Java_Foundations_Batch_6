package com.cmdd.app;

import java.util.HashSet;
import java.util.Iterator;

import com.cmdd.model.*;
import com.cmdd.util.StringUtils;

public class App {

    public static void main(String[] args) {

        // 1. Customer de-duplication using HashSet

        HashSet<Customer> customers = new HashSet<>();

        customers.add(new Customer("Kishore@gmail.com"));
        customers.add(new Customer(" KISHORE@gmail.com "));
        customers.add(new Customer("asha@gmail.com"));

        System.out.println("CUSTOMER DE-DUPLICATION");

        System.out.println("Unique customers: " + customers.size());

        Iterator<Customer> iterator = customers.iterator();

        while (iterator.hasNext()) {

            System.out.println(iterator.next());
        }


        // 2. Comparing two Customer objects

        System.out.println("\nCUSTOMER OBJECT COMPARISON");

        Customer customer1 = new Customer("test@gmail.com");

        Customer customer2 = new Customer(" TEST@gmail.com ");

        System.out.println("Objects equal: " +
                customer1.equals(customer2));

        System.out.println("Hash codes equal: " +
                (customer1.hashCode() == customer2.hashCode()));

        System.out.println("Customer: " + customer1);


        // 3. String cleaning methods

        System.out.println("\nSTRING CLEANING");

        String fullName = "  Kishore Kumar  ";

        String[] nameParts = fullName.trim().split("\\s+");

        System.out.println("First name: " + nameParts[0]);

        System.out.println("Last name: " +
                nameParts[nameParts.length - 1]);

        System.out.println("Clean email: " +
                StringUtils.cleanEmail(" KISHORE@GMAIL.COM "));

        System.out.println("Masked phone: " +
                StringUtils.maskPhone("98765-43210"));


        // String immutability

        System.out.println("\nSTRING IMMUTABILITY");

        String original = "  Hello Java  ";

        String cleaned = original.trim();

        System.out.println("Original: [" + original + "]");

        System.out.println("Cleaned: [" + cleaned + "]");


        // String Constant Pool

        System.out.println("\nSTRING CONSTANT POOL");

        String word1 = "Java";
        String word2 = "Java";
        String word3 = new String("Java");

        System.out.println(word1 == word2);

        System.out.println(word1 == word3);

        System.out.println(word1.equals(word3));


        // 4. Default and Static Interface Methods

        System.out.println("\nNOTIFICATIONS");

        EmailNotifier email = new EmailNotifier();

        email.showStatus();

        email.send("Welcome by email");


        SmsNotifier sms = new SmsNotifier();

        sms.showStatus();

        sms.send("Welcome by SMS");


        System.out.println("Valid message: " +
                Notifier.isValidMessage("Hello"));


        // 5. Marker Interface

        System.out.println("\nMARKER INTERFACE");

        SystemAlert alert =
                new SystemAlert("Server backup completed");

        if (alert instanceof ImportantMessage) {

            System.out.println("Important message: " +
                    alert.getMessage());
        }


        // Functional Interface

        System.out.println("\nFUNCTIONAL INTERFACE");

        MessagePrinter printer = message ->
                System.out.println("Message: " + message);

        printer.print("Customer record saved");

    }
}