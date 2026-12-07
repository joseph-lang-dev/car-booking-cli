package com.joseph.car;

public class CarService {
    private CarDao carDao = new CarDao();

    public Car[] fetchAllCars() {
        return carDao.getAllCars();
    }
}
