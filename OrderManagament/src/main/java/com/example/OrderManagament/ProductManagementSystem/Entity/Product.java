package com.example.OrderManagament.ProductManagementSystem.Entity;

import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    private String name;
    private float price;
    private Integer quantity;

    @ManyToMany(mappedBy = "products")
    @JsonBackReference
    private List<Orders> orders;
}
