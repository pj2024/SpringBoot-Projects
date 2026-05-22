package com.example.simpleWebApp.controller;

import com.example.simpleWebApp.model.product;
import com.example.simpleWebApp.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProdectControler {

    @Autowired
    productService productService;

    @RequestMapping("/products")
    public List<product> getProducts() {
        return productService.productList();
    }

    @RequestMapping("/products/{id}")
    public product getProduct(@PathVariable int id) {
        return productService.getProductById(id);
    }
}
