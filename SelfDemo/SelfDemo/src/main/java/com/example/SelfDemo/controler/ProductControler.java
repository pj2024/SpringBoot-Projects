package com.example.SelfDemo.controler;

import com.example.SelfDemo.model.Product;
import com.example.SelfDemo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductControler {

    @Autowired
    ProductService service;

    @RequestMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/productget")
    public List<Product> getProductsByGet(){
        return service.getProducts();
    }

    @RequestMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return service.getProduct(id);
    }

    @GetMapping("/productget/{id}")
    public Product getProductByGetID(@PathVariable int id){
        return service.getProduct(id);
    }

    @RequestMapping("/product")
    public void addProduct(@RequestBody Product product){
        System.out.println(product.toString());
        service.addProduct(product);
    }

    @PostMapping("/productpost")
    public void addProductsByPost(@RequestBody Product products){
        service.addProduct(products);
    }

}
