package com.example.OrderManagament.OrderManagementSystem.Entity;

import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;
    private LocalDate orderDate;
    private float Amount;
    private String status;
    private String paymentMethod;
    @ManyToOne
    @JsonManagedReference
    @JoinColumn(name = "user_id")
    private Users user;
    @ManyToMany
    @JoinTable(
            name = "order_product",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    @JsonManagedReference
    private List<Product> products;
}
