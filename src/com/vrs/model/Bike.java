package com.vrs.model;

public class Bike extends Vehicle {

    public Bike(String registrationNumber) {
        super(VehicleType.BIKE, registrationNumber);
    }

    @Override
    double lateFee(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Invalid late days");
        }
        return days * 100;
    }
}

