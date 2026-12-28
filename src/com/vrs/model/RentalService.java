package com.vrs.model;

public class RentalService {
    public double calculateRentalAmount(Rental rental) {
        double dailyRate = rental.getVehicle().getVehicleType().getDailyRate();
        double rent = dailyRate * rental.getDaysUsed();
        double lateFee = rental.getVehicle().lateFee(rental.getLateDays());
        return rent + lateFee;
    }
}



