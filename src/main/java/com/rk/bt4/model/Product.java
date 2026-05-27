package com.rk.bt4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int quantity;
}