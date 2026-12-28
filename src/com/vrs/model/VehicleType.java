package com.vrs.model;

public enum VehicleType {
    CAR(2000),
    BIKE(500),
    VAN(3000);

    private double dailyRate;
    VehicleType(double dailyRate) {
        this.dailyRate = dailyRate;
    }
    public double getDailyRate() {
        return dailyRate;
    }
}
