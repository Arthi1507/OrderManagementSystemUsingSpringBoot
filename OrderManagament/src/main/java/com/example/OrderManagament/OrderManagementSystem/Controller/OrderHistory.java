package com.example.OrderManagament.OrderManagementSystem.Controller;

import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import com.example.OrderManagament.OrderManagementSystem.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderHistory {
    @Autowired
    OrdersService service;
    @GetMapping("/getOrders")
    public Orders getAllOrders(@RequestParam int orderId){
      return   service.getOrder(orderId);
    }
}
