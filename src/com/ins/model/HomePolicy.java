package com.ins.model;

public class HomePolicy extends Policy {
    private double houseValue;
    public HomePolicy(String policyNumber, PolicyStatus status, double houseValue) {
        super(policyNumber, status);
        if (houseValue <= 0) {
            throw new IllegalArgumentException("Invalid house value");
        }
        this.houseValue = houseValue;
    }

    @Override
    public double calculatePremium() {
        return houseValue * 0.0015;
    }
}

