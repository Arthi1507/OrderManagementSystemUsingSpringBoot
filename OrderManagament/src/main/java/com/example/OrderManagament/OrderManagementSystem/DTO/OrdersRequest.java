package com.example.OrderManagament.OrderManagementSystem.DTO;

import lombok.Data;

import java.time.LocalDate;
@Data
public class OrdersRequest {
    private LocalDate orderDate;
    private  float Amount;
    private  String status;
    private  String paymentMethod;
}
