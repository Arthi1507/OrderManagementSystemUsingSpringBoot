package com.example.OrderManagament.OrderManagementSystem.Service;

import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersRequest;
import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersResponse;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import com.example.OrderManagament.OrderManagementSystem.Mapper.OrdersMapper;
import com.example.OrderManagament.OrderManagementSystem.Repository.OrdersRepository;
import com.example.OrderManagament.OrderManagementSystem.ServiceInterface.OrdersServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrdersService implements OrdersServiceInterface {
    @Autowired
    OrdersRepository repository;

    public OrdersResponse saveOrder(OrdersRequest orderReq) {
        Orders orders= OrdersMapper.toEntity(orderReq);
        Orders saved=  repository.save(orders);
        return OrdersMapper.toResponse(saved);
    }

    @Override
    public Orders getOrder(int orderId) {
      Orders orders=   repository.findById(orderId).get();
        return orders;
    }
}
