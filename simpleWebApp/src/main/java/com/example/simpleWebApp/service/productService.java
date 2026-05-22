package com.example.simpleWebApp.service;

import com.example.simpleWebApp.model.product;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class productService {

    List<product> products = Arrays.asList(
            new product(101, "Iphone",50000),
            new product(102, "Canon Camera", 70000),
            new product(103,"Shure Mic", 40000));

    public List<product> productList()
    {
        return products;
    }

    public product getProductById(int id) {
        return products.stream()
                .filter(product -> product.getProductId() == id)
                .findFirst().get();
    }
}
