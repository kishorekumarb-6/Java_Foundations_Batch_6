package com.vrs.model;

public class Car extends Vehicle implements Insurable{
    public Car(String registrationNumber) {
        super(VehicleType.CAR, registrationNumber);
    }

    @Override
    double lateFee(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Invalid late days");
        }
        return days * 200;
    }

    @Override
    public double calculateInsurancePremium() {
        return getVehicleType().getDailyRate() * 0.10;
    }
}



