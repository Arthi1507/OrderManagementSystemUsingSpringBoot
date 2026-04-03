package com.example.OrderManagament.OrderManagementSystem.Controller;

import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersRequest;
import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersResponse;
import com.example.OrderManagament.OrderManagementSystem.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Autowired
    OrdersService service;
    @PostMapping("/saveOrderReq")
    public OrdersResponse saveNewOrder(@RequestBody OrdersRequest req){
        return  service.saveOrder(req);

    }
}
