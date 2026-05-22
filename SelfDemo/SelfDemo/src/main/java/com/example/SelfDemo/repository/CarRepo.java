package com.example.SelfDemo.repository;

import com.example.SelfDemo.model.Cars;
import com.example.SelfDemo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepo extends JpaRepository<Cars, Integer> {

}
