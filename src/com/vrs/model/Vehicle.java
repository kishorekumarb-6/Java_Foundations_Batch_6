package com.vrs.model;

public abstract class Vehicle {
    private String registrationNumber;
    private VehicleType vehicleType;
    Vehicle(VehicleType vehicleType, String registrationNumber) {

        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required");
        }

        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }
        this.registrationNumber = registrationNumber.trim();
        this.vehicleType = vehicleType;
    }

    // Getters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    // Abstract method
    abstract double lateFee(int days);
}
