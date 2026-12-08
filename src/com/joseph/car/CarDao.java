package com.joseph.car;

import java.math.BigDecimal;
import java.util.UUID;


public class CarDao {
    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(UUID.randomUUID(), new BigDecimal("150.00"), Brand.HONDA, "jfkdsjfkf", false),
                new Car(UUID.randomUUID(), new BigDecimal("250.00"), Brand.BMW, "jfkdsjfkdsjkd343", false),
                new Car(UUID.randomUUID(), new BigDecimal("300.00"), Brand.TOYOTA, "jfksdj3i2fjsnfds", true)
        };
    }

    public Car findCar(UUID carID) {
        if (carID != null) {

            for (Car curCar : cars) {
                if (carID.equals(curCar.getCarId())) {
                    return curCar;
                }
            }
        }
        return null;
    }

    public Car[] getAllCars() {
        return cars.clone();
    }

}
