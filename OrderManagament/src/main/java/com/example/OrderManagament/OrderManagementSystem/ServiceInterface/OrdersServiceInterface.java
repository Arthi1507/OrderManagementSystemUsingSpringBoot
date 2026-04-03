package com.example.OrderManagament.OrderManagementSystem.ServiceInterface;

import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersRequest;
import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersResponse;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;


public interface OrdersServiceInterface {
    public OrdersResponse saveOrder(OrdersRequest orderReq);
    public Orders getOrder(int orderId);
}
