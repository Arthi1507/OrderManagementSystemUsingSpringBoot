package com.example.OrderManagament.ProductManagementSystem.DTO;

import lombok.Data;

@Data
public class ProductResponse {

    private Integer productId;
    private String name;
    private float price;
    private Integer quantity;
}
