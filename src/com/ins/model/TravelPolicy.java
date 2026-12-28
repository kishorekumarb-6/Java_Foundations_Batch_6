package com.ins.model;

public class TravelPolicy extends Policy {
    private int travelDays;
    public TravelPolicy(String policyNumber, PolicyStatus status, int travelDays) {
        super(policyNumber, status);
        if (travelDays <= 0) {
            throw new IllegalArgumentException("Invalid travel days");
        }
        this.travelDays = travelDays;
    }

    @Override
    public double calculatePremium() {
        return travelDays * 150;
    }
}

