package com.example.OrderManagament.AddressmanagementSystem.Mapper;

import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressRequest;
import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressResponse;
import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AddressMapper {
    //  dto → Entity
    public Address toEntity(AddressRequest req) {
        if (req == null) return null;

        Address address = new Address();
        address.setStreet(req.getStreet());
        address.setCity(req.getCity());
        address.setPinCode(req.getPinCode());
        address.setAddressType(req.getAddressType());

        return address;
    }

    // 🔹 Entity →DTo
    public AddressResponse toDTO(Address address) {
        if (address == null) return null;

        AddressResponse res = new AddressResponse();
        res.setAId(address.getAId());
        res.setStreet(address.getStreet());
        res.setCity(address.getCity());
        res.setPinCode(address.getPinCode());
        res.setAddressType(address.getAddressType());

        return res;
    }
}
