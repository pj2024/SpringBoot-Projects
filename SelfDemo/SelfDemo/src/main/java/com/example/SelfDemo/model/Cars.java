package com.example.SelfDemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cars {

    @Id
    private int carId;
    private String carName;
    private String carCompany;
    private String carColor;

    public Cars(){

    }
    public Cars(int carId, String carName, String carCompany, String carColor) {
        this.carId = carId;
        this.carName = carName;
        this.carCompany = carCompany;
        this.carColor = carColor;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCarCompany() {
        return carCompany;
    }

    public void setCarCompany(String carCompany) {
        this.carCompany = carCompany;
    }

    public String getCarColor() {
        return carColor;
    }

    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }
}
