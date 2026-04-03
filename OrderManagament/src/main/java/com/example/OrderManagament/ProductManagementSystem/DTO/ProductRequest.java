package com.example.OrderManagament.ProductManagementSystem.DTO;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private float price;
    private Integer quantity;
}
