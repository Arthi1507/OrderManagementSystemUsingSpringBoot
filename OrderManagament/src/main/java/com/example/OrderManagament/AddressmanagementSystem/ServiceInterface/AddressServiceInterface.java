package com.example.OrderManagament.AddressmanagementSystem.ServiceInterface;

import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressRequest;
import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressResponse;
import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;

import java.util.List;

public interface AddressServiceInterface {
    public AddressResponse saveAddress(AddressRequest addressRes);
    public List<Address> getAllAddress();
    public AddressResponse updateAddress(Integer id, AddressRequest req);

}
