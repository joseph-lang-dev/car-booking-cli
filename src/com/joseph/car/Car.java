package com.joseph.car;

import java.math.BigDecimal;
import java.util.UUID;

public class Car {
    private UUID carId;
    private BigDecimal pricePerDay;
    private Brand brand;
    private String regNumber;
    private boolean isElectric;

    public Car(UUID carId, BigDecimal pricePerDay, Brand brand, String regNumber, boolean isElectric) {
        this.carId = carId;
        this.pricePerDay = pricePerDay;
        this.brand = brand;
        this.regNumber = regNumber;
        this.isElectric = isElectric;
    }

    public UUID getCarId() {
        return carId;
    }

    public BigDecimal getPricePerDay() {
        return pricePerDay;
    }

    public Brand getBrand() {
        return this.brand;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public boolean isElectric() {
        return isElectric;
    }

}
