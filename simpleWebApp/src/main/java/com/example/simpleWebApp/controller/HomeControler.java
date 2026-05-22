package com.example.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeControler {

    @RequestMapping("/")
    public String greet(){
        return "Hello World!";
    }

    @RequestMapping("/about")
    public String about(){
        return "This is the about page!";
    }
}
