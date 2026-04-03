package com.example.OrderManagament.UserManagementSystem.Entity;


import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer UserId;
    private String UserName;
    private  String UserEmail;
    private  Long UserNumber;
    @OneToOne(mappedBy = "user")
    @JsonManagedReference
    Address address;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonBackReference
    private List<Orders> orders;

}
