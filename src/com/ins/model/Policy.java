package com.ins.model;

public abstract class Policy {

    private String policyNumber;
    private PolicyStatus status;

    Policy(String policyNumber, PolicyStatus status) {
        if (policyNumber == null || policyNumber.isBlank()) {
            throw new IllegalArgumentException("Policy number is required");
        }
        if (status == null) {
            throw new IllegalArgumentException("Policy status is required");
        }
        this.policyNumber = policyNumber.trim();
        this.status = status;
    }


    public String getPolicyNumber() {
        return policyNumber;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public abstract double calculatePremium();

}
