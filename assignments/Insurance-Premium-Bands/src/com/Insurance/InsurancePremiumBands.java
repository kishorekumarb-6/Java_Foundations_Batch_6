package com.Insurance;


public class InsurancePremiumBands {

    public static void main(String[] args) {

        // Applicant details
        String[] names = {
            "Kavya", "Arun", "Dev", "Ravi",
            "Nila", "Hari", "Meena", "John"
        };

        int[] ages = {25, 34, 42, 29, 52, 38, 47, 65};

        double[] weights = {60, 75, 88, 45, 82, 68, 105, 70};

        double[] heights = {1.65, 1.72, 1.75, 1.60,
                            1.70, 1.68, 1.80, 1.65};

        String[] smokingStatus = {
            "No", "Yes", "No", "No",
            "Yes", "No", "Yes", "No"
        };

        int[] policyTerm = {10, 10, 20, 20, 10, 20, 10, 20};

        int eligibleCount = 0;

        System.out.println("===== INSURANCE PREMIUM REPORT =====");

        // Normal for loop
        for (int i = 0; i < names.length; i++) {

            System.out.println("\nApplicant: " + names[i]);

            // Check eligibility
            if (ages[i] < 18 || ages[i] > 60 ||
                weights[i] <= 0 || heights[i] <= 0 ||
                (policyTerm[i] != 10 && policyTerm[i] != 20) ||
                (!smokingStatus[i].equalsIgnoreCase("Yes") &&
                 !smokingStatus[i].equalsIgnoreCase("No"))) {

                System.out.println("Status: INELIGIBLE");

                break;
            }

            // Calculate BMI
            double bmi = weights[i] / (heights[i] * heights[i]);

            String bmiCategory;
            double bmiLoading;

            // BMI classification using nested if
            if (bmi < 18.5) {

                bmiCategory = "Underweight";
                bmiLoading = 10;

            } else {

                if (bmi < 25) {

                    bmiCategory = "Normal";
                    bmiLoading = 0;

                } else {

                    if (bmi < 30) {

                        bmiCategory = "Overweight";
                        bmiLoading = 10;

                    } else {

                        bmiCategory = "Obese";
                        bmiLoading = 20;
                    }
                }
            }

            // Smoking loading
            double smokerLoading = 0;

            if (smokingStatus[i].equalsIgnoreCase("Yes")) {
                smokerLoading = 25;
            }

            // Determine age band
            int ageBand;

            if (ages[i] >= 18 && ages[i] <= 30) {
                ageBand = 1;
            }
            else if (ages[i] >= 31 && ages[i] <= 45) {
                ageBand = 2;
            }
            else {
                ageBand = 3;
            }

            // Calculate base premium using switch-case
            int basePremium = 0;

            switch (ageBand) {

                case 1:
                    if (policyTerm[i] == 10) {
                        basePremium = 5000;
                    } else {
                        basePremium = 7500;
                    }
                    break;

                case 2:
                    if (policyTerm[i] == 10) {
                        basePremium = 7000;
                    } else {
                        basePremium = 10000;
                    }
                    break;

                case 3:
                    if (policyTerm[i] == 10) {
                        basePremium = 9000;
                    } else {
                        basePremium = 13000;
                    }
                    break;

                default:
                    basePremium = 0;
                    break;
            }

            // Calculate total loading
            double totalLoading = bmiLoading + smokerLoading;

            // Calculate final premium
            double finalPremium =
                    basePremium + (basePremium * totalLoading / 100);

            // Display results
            System.out.println("Age: " + ages[i]);
            System.out.println("BMI: " + bmi);
            System.out.println("BMI Category: " + bmiCategory);
            System.out.println("Smoking Status: " + smokingStatus[i]);
            System.out.println("Policy Term: " + policyTerm[i] + " years");
            System.out.println("Base Premium: Rs. " + basePremium);
            System.out.println("Total Loading: " + totalLoading + "%");
            System.out.println("Final Premium: Rs. " + finalPremium);
            System.out.println("Status: ELIGIBLE");

            eligibleCount++;
        }

        System.out.println("\nTotal Eligible Applicants: " + eligibleCount);
    }
}
