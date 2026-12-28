package com.ins.app;

import com.ins.model.*;

public class App {
    public static void main(String[] args){
        Policy[] policies = {
                new MotorPolicy("M101", PolicyStatus.ACTIVE, 500000),
                new HealthPolicy("H101", PolicyStatus.ACTIVE, 30, 200000),
                new TravelPolicy("T101", PolicyStatus.ACTIVE, 5),
                new HomePolicy("HM101", PolicyStatus.ACTIVE, 2000000)
        };

        // 2. Runtime polymorphism
        System.out.println("===== POLICY DETAILS =====");

        for (int i = 0; i < policies.length; i++) {
            System.out.println(policies[i].getPolicyNumber());
            System.out.println(policies[i].calculatePremium());
        }

        // 3. Two-dimensional array
        double[][] premiums = {
                {10000, 12000},
                {8000, 9000}
        };

        String[] regions = {"North", "South"};
        double grandTotal = 0;

        System.out.println("\n===== 2D ARRAY =====");

        for (int i = 0; i < premiums.length; i++) {
            double total = 0;
            for (int j = 0; j < premiums[i].length; j++) {
                total = total + premiums[i][j];
            }

            System.out.println(regions[i] + ": " + total);
            grandTotal = grandTotal + total;
        }

        System.out.println("Grand Total: " + grandTotal);

        // 4. Jagged array
        double[][] jagged = {
                {10000, 12000},
                {8000, 9000, 11000}
        };

        System.out.println("\n===== JAGGED ARRAY =====");

        for (int i = 0; i < jagged.length; i++) {
            double total = 0;
            for (int j = 0; j < jagged[i].length; j++) {
                total = total + jagged[i][j];
            }
            System.out.println(regions[i] + ": " + total);
        }


        // 5. Validation
        try {
            new MotorPolicy(" ", PolicyStatus.ACTIVE, 500000);
        }

        catch (IllegalArgumentException e) {
            System.out.println("\nRejected: " + e.getMessage());
        }
    }
}
