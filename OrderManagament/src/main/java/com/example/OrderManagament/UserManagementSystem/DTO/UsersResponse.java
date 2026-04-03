package com.example.OrderManagament.UserManagementSystem.DTO;

import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import lombok.Data;

import java.util.List;
@Data
public class UsersResponse {
    private Integer userId;
    private String userName;
    private String userEmail;
    private Long userNumber;


    private Address address;
    private List<Orders> orders;
}
