package com.example.OrderManagament.AddressmanagementSystem.DTO;

import lombok.Data;

@Data
public class AddressResponse  {
    private Integer aId;
    private String street;
    private String city;
    private String pinCode;
    private String addressType;
}
