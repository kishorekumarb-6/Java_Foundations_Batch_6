package com.vrs.app;

import com.vrs.model.*;

public class App {
    public static void main(String[] args) {

        // Creating vehicle objects
        Car car = new Car("TN01AB1234");
        Bike bike = new Bike("TN02CD5678");
        Van van = new Van("TN03EF9012");

        // Creating customers
        Customer c1 = new Customer(101, "Kishore");
        Customer c2 = new Customer(102, "Karan");
        Customer c3 = new Customer(103, "Roy");

        // Creating Rental objects
        Rental r1 = new Rental(car, c1, 3, 1);
        Rental r2 = new Rental(bike, c2, 2, 2);
        Rental r3 = new Rental(van, c3, 4, 0);

        // Creating service objects
        RentalService rentalService = new RentalService();
        BillingService billingService = new BillingService();
        PrintingService printingService = new PrintingService();

        // Car rental
        double carAmount = rentalService.calculateRentalAmount(r1);
        String carBill = billingService.createBill(r1, carAmount);
        printingService.printBill(carBill);

        // Bike rental
        double bikeAmount = rentalService.calculateRentalAmount(r2);
        String bikeBill = billingService.createBill(r2, bikeAmount);
        printingService.printBill(bikeBill);

        // Van rental
        double vanAmount = rentalService.calculateRentalAmount(r3);
        String vanBill = billingService.createBill(r3, vanAmount);
        printingService.printBill(vanBill);

        // Insurance demonstration
        System.out.println("===== INSURANCE DETAILS =====");
        System.out.println("Car Insurance: " + car.calculateInsurancePremium());
        System.out.println("Van Insurance: " + van.calculateInsurancePremium());

        // Registration number validation
        System.out.println();
        try {
            new Car(" ");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
