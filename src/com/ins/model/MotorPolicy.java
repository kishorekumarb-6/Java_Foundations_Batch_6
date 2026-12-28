package com.ins.model;

public class MotorPolicy extends Policy {
    private double vehicleValue;
    public MotorPolicy(String policyNumber, PolicyStatus status, double vehicleValue) {
        super(policyNumber, status);
        if (vehicleValue <= 0) {
            throw new IllegalArgumentException("Invalid vehicle value");
        }
        this.vehicleValue = vehicleValue;
    }

    @Override
    public double calculatePremium() {
        return vehicleValue * 0.02;
    }
}

