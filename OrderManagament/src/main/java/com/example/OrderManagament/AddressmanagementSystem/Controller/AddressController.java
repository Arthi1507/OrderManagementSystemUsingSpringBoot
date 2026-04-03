package com.example.OrderManagament.AddressmanagementSystem.Controller;

import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressRequest;
import com.example.OrderManagament.AddressmanagementSystem.DTO.AddressResponse;
import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.AddressmanagementSystem.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AddressController {
    @Autowired
    AddressService service;
    @PostMapping("/saveAddress")
    public AddressResponse saveNewAddress(@RequestBody AddressRequest req){
        return    service.saveAddress(req);
    }
    @GetMapping("/getAdd")
    public List<Address> getAddress(){
        return  service.getAllAddress();
    }
    @PutMapping("/NewUpdate")
    public  AddressResponse UpdateNewAddress(@RequestParam Integer id,@RequestBody AddressRequest req){
        return service.updateAddress(id, req);
    }
}
