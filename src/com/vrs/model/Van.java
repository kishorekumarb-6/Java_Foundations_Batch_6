package com.vrs.model;

public class Van extends Vehicle implements Insurable{
    public Van(String registrationNumber) {
        super(VehicleType.VAN, registrationNumber);
    }

    @Override
    double lateFee(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Invalid late days");
        }
        return days * 300;
    }

    @Override
    public double calculateInsurancePremium() {
        return getVehicleType().getDailyRate() * 0.15;
    }
}


