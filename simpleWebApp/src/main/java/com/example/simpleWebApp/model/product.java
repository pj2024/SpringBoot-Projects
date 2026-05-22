package com.example.simpleWebApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class product {

    private int productId;
    private String productName;
    private int productPrice;
}
