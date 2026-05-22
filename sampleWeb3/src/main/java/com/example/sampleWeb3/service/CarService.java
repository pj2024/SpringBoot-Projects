package com.example.sampleWeb3.service;

import com.example.sampleWeb3.model.Car;
import com.example.sampleWeb3.repo.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    @Autowired
    CarRepo repo;

    public List<Car> getAllCars() {
        return repo.findAll();

    }


    public Car getCarById(int id) {
        return repo.findById(id).get();
    }
}
