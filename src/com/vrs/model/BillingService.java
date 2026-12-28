package com.vrs.model;

public class BillingService {
    public String createBill(Rental rental, double amount) {
        String bill = "";
        bill = bill + "\n===== RENTAL BILL =====\n";
        bill = bill + "Customer: " + rental.getCustomer().getName() + "\n";
        bill = bill + "Customer ID: " + rental.getCustomer().getCustomerId() + "\n";
        bill = bill + "Vehicle Type: " + rental.getVehicle().getVehicleType() + "\n";
        bill = bill + "Registration: " + rental.getVehicle().getRegistrationNumber() + "\n";
        bill = bill + "Daily Rate: " + rental.getVehicle().getVehicleType().getDailyRate() + "\n";
        bill = bill + "Days Used: " + rental.getDaysUsed() + "\n";
        bill = bill + "Late Days: " + rental.getLateDays() + "\n";
        bill = bill + "Total Amount: Rs. " + amount + "\n";
        bill = bill + "=======================\n";
        return bill;
    }
}