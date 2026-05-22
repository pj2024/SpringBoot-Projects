package com.example.sampleWeb3.contoller;

import com.example.sampleWeb3.model.Car;
import com.example.sampleWeb3.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CarController {

    @Autowired
    CarService service;

    @GetMapping("/cars")
    public List<Car> getAllCars(){
       return service.getAllCars();
    }

    @GetMapping("/cars/{id}")
    public Car getCarById(@PathVariable int id){
        return service.getCarById(id);
    }


}
