package com.example.SelfDemo.controler;

import com.example.SelfDemo.model.Cars;
import com.example.SelfDemo.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CarControler {

    @Autowired
    CarService carService;

    @GetMapping("/")
    public String home() {
        return "Spring Boot Application Running";
    }

    @GetMapping("/cars")
    public List<Cars> getCars(){
        return carService.getCars();
    }

    @GetMapping("/cars/{id}")
    public Cars getCarById(@PathVariable int id){
        return carService.getCarById(id);
    }

    @PostMapping("/cars")
    public void addCar(@RequestBody Cars car){
        carService.addCar(car);
    }

    @PutMapping("/cars")
    public void putCar(@RequestBody Cars car){
        carService.putCar(car);
    }

    @DeleteMapping("/cars/{id}")
    public void deleteCar(@PathVariable int id){
        carService.deleteCar(id);
    }
}
