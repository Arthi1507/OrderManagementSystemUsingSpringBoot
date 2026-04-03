package com.example.OrderManagament.OrderManagementSystem.DTO;

import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrdersResponse {
    private Integer orderId;
    private LocalDate orderDate;
    private float amount;
    private String status;
    private String paymentMethod;
    private List<Product> products;

}
