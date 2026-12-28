package com.ins.model;

public class HealthPolicy extends Policy {
    private int age;
    private double coverageAmount;
    public HealthPolicy(String policyNumber, PolicyStatus status,int age, double coverageAmount) {
        super(policyNumber, status);
        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("Invalid age");
        }
        if (coverageAmount <= 0) {
            throw new IllegalArgumentException("Invalid coverage amount");
        }
        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    @Override
    public double calculatePremium() {
        return (coverageAmount * 0.01) + (age * 100);
    }
}

