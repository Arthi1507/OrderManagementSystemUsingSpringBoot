package com.example.OrderManagament.CommonController;

import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommonController {
     CommonService service;
     @PostMapping("/LinkWithUserAndAddress")
    public Address saveUserAndAddress(@RequestParam int userId,@RequestParam int addressId){
        return  service.linkUserAndAddress(userId, addressId);
    }
    @PostMapping("/LinkOrderWithProduct")
    public Orders saveOrderWithProduct(@RequestParam  int orderId,@RequestParam int productId){
         return  service.OrderWithProduct(orderId, productId);
    }
     @PostMapping("/LinkWithUserAndOrder")
    public Orders saveAllUserWithOrders(@RequestParam int userId,@RequestParam int orderId){
          return  service.saveUserWithOrders(userId, orderId);
    }

}
