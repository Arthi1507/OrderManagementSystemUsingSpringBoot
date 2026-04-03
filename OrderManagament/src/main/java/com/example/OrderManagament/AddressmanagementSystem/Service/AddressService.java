package com.example.OrderManagament.AddressmanagementSystem.Service;

import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressRequest;
import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressResponse;
import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.AddressmanagementSystem.Mapper.AddressMapper;
import com.example.OrderManagament.AddressmanagementSystem.Repository.AddressRepository;
import com.example.OrderManagament.AddressmanagementSystem.ServiceInterface.AddressServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService implements AddressServiceInterface {
    @Autowired
    AddressRepository repository;
    @Override
    public AddressResponse saveAddress(AddressRequest addressRes) {
        Address req= AddressMapper.toEntity(addressRes);
        Address saved=  repository.save(req);
        return AddressMapper.toDTO(saved);
    }

    @Override
    public List<Address> getAllAddress() {
        return  repository.findAll();
    }
    public AddressResponse updateAddress(Integer id, AddressRequest req) {

        Address address = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));


            address.setStreet(req.getStreet());
            address.setCity(req.getCity());
            address.setPinCode(req.getPinCode());
            address.setAddressType(req.getAddressType());

        Address updated = repository.save(address);


        return AddressMapper.toDTO(updated);
    }
}
