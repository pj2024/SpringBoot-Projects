package com.example.SelfDemo.service;

import com.example.SelfDemo.model.Cars;
import com.example.SelfDemo.repository.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CarService {

    @Autowired
    CarRepo repo;

    List<Cars> cars = new ArrayList<>(Arrays.asList(
            new Cars(101,"Polo","WoksWagon", "Red"),
            new Cars(102, "Swift", "Maruti Suzuki","Red"),
            new Cars(103, "Safari", "Tata", "Golden"),
            new Cars(104, "Harrier", "Tata","Red"),
            new Cars(105, "M5 Compition", "BMW", "White")
    ));


//    public List<Cars> getCars() {
//        return cars;
//    }

    public List<Cars> getCars() {
        return repo.findAll();
    }

//    public Cars getCarById(int id) {
//        for (Cars car : cars) {
//            if (car.getCarId() == id) {
//                return car;
//            }
//        }
//        return null;
//    }

    public Cars getCarById(int id){
        return repo.findById(id).get();
    }

//    public void addCar(Cars car) {
//        cars.add(car);
//    }


    public void addCar(Cars cars){
        repo.save(cars);
    }

//    public void putCar(Cars car) {
//        for (int i = 0; i< cars.size(); i++) {
//            if (cars.get(i).getCarId() == car.getCarId()) {
//                cars.set(i, car);
//            }
//        }
//    }

    public void putCar(Cars cars){
        repo.save(cars);
    }

//    public void deleteCar(int id) {
//        for(int i = 0; i< cars.size(); i++) {
//            if (cars.get(i).getCarId() == id) {
//                cars.remove(i);
//            }
//        }
//    }


    public void deleteCar(int id){
        repo.deleteById(id);
    }

}
