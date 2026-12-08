package com.joseph.car;

import java.util.UUID;

public class CarService {
    private CarDao carDao = new CarDao();

    public Car[] fetchAllCars() {
        return carDao.getAllCars();
    }


    public Car findCar(UUID carID) {
        return carDao.findCar(carID);
    }
}
