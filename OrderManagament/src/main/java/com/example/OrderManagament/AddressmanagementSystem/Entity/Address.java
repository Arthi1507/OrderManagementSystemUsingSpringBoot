package com.example.OrderManagament.AddressmanagementSystem.Entity;

import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer AId;
    private String  street;
    private  String city;
    private String PinCode ;
    private String AddressType;
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private Users user;
}
