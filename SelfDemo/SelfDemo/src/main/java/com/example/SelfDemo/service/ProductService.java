package com.example.SelfDemo.service;

import com.example.SelfDemo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//import java.util.stream.*;

@Service
public class ProductService {

    List<Product> productList = new ArrayList<>(Arrays.asList(
            new Product(101, "Mobile", 34000),
            new Product(102, "Laptop", 75000),
            new Product(103, "Bike", 140000)));

    public List<Product> getProducts() {
        return productList;
    }


    public Product getProduct(int id) {
        return productList.stream()
                .filter(p -> p.getProdID() == id)
                .findFirst().get();
    }

    public void addProduct(Product product) {
        productList.add(product);
    }
}
