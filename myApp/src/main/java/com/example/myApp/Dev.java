package com.example.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    //Autowire it goes by Type like in this Laptop not the name laptop
    // @Autowired // field injection 
    // private Laptop laptop;

    @Autowired
    @Qualifier("laptop") 
    private Computer comp;

    // constructur injection
    // public Dev(Laptop laptop){
    //     this.laptop = laptop;
    // }

    // @Autowired
    // public void setLaptop(Laptop laptop){
    //     this.laptop = laptop;
    // }


    public void build(){
        comp.compile();
        System.out.println("working on Awsome Project.");
    }
}

 
