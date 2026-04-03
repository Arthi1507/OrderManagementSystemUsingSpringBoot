package com.example.OrderManagament.AddressmanagementSystem.DTO;

import lombok.Data;

@Data
public class AddressRequest {
    private String street;
    private String city;
    private String pinCode;
    private String addressType;
}
