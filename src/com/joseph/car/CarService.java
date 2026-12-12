package com.joseph.car;

import java.util.UUID;

public class CarService {
    private CarDao carDao = new CarArrayDataAccessService();

    public Car[] fetchAllCars() {
        return carDao.fetchAllCars();
    }


    public Car findCar(UUID carID) {
        return carDao.findCar(carID);
    }
}
