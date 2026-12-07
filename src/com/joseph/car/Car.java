package com.joseph.car;

import java.util.UUID;

public class Car {
    private UUID carId;
    private double pricePerDay;
    private Brand brand;

    public Car(UUID carId, double pricePerDay, Brand brand) {
        this.carId = carId;
        this.pricePerDay = pricePerDay;
        this.brand = brand;
    }

    public UUID getCarId() {
        return carId;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public Brand getBrand() {
        return this.brand;
    }

}
