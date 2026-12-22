package com.bank.eligibility;


public class LoanEligibility {

    public static void main(String[] args) {

        String[] names = {
            "Kavya", "Arun", "Dev", "Ravi", "Nila",
            "Hari", "Meena", "Rohan", "Sara", "John"
        };

        int[] ages = {
            28, 24, 35, -5, 30, 40, 45, 32, 29, 64
        };

        double[] income = {
            50000, 30000, 60000, 40000, 0,
            55000, 70000, 40000, 45000, 90000
        };

        double[] emi = {
            12000, 14000, 10000, 8000, 5000,
            10000, 20000, 12000, 16000, 10000
        };

        int[] creditScore = {
            780, 720, 680, 720, 750,
            900, 760, 740, 620, 800
        };

        String[] employment = {
            "Salaried", "Salaried", "Self-employed",
            "Salaried", "Salaried", "Salaried",
            "Salaried", "Salaried", "Self-employed",
            "Salaried"
        };

        int[] existingLoans = {
            0, 1, 2, 0, 0, 0, 1, 3, 0, 0
        };

        int approved = 0;
        int approvalLimit = 3;

        System.out.println("========== LOAN ELIGIBILITY REPORT ==========");

        System.out.printf("%-10s %-6s %-12s %-12s %-10s %-18s %-20s%n",
                "Name", "Age", "EMI Ratio", "Credit Band",
                "Interest", "Loan Product", "Decision");

        System.out.println(
                "-----------------------------------------------------------------------------------------------"
        );

        for (int i = 0; i < names.length; i++) {

            if (approved >= approvalLimit) {
                System.out.println("\nDaily approval limit reached!");
                break;
            }

            if (ages[i] < 0 || income[i] <= 0 ||
                creditScore[i] < 300 || creditScore[i] > 850 ||
                emi[i] < 0) {

                System.out.printf("%-10s %-6d INVALID%n",
                        names[i], ages[i]);

                continue;
            }

            double emiRatio = emi[i] / income[i];

            int scoreBand;

            if (creditScore[i] >= 750) {
                scoreBand = 1;
            }
            else if (creditScore[i] >= 700) {
                scoreBand = 2;
            }
            else if (creditScore[i] >= 650) {
                scoreBand = 3;
            }
            else {
                scoreBand = 4;
            }

            String creditBand;
            double interestRate;
            String loanProduct;

            switch (scoreBand) {

                case 1:
                    creditBand = "Excellent";
                    interestRate = 8.5;
                    loanProduct = "Premium Loan";
                    break;

                case 2:
                    creditBand = "Good";
                    interestRate = 10.5;
                    loanProduct = "Standard Loan";
                    break;

                case 3:
                    creditBand = "Fair";
                    interestRate = 12.5;
                    loanProduct = "Basic Loan";
                    break;

                default:
                    creditBand = "Low";
                    interestRate = 0.0;
                    loanProduct = "No Offer";
                    break;
            }

            String decision;

            if (ages[i] < 21 || ages[i] > 60) {

                decision = "Rejected - Age";

            }
            else if (emiRatio > 0.40) {

                decision = "Rejected - EMI";

            }
            else if (interestRate == 0.0) {

                decision = "Rejected - Credit";

            }
            else if (employment[i].equalsIgnoreCase("Salaried") ||
                     employment[i].equalsIgnoreCase("Self-employed")) {

                if (existingLoans[i] <= 2) {
                    decision = "APPROVED";
                }
                else {
                    decision = "Rejected - Loans";
                }

            }
            else {

                decision = "Rejected - Employment";
            }

            System.out.printf("%-10s %-6d %9.1f%% %-12s %7.2f%% %-18s %-20s%n",
                    names[i],
                    ages[i],
                    emiRatio * 100,
                    creditBand,
                    interestRate,
                    loanProduct,
                    decision
            );

            if (decision.equals("APPROVED")) {
                approved++;
            }
        }

        System.out.println("\nTotal approvals: " + approved);
    }
}