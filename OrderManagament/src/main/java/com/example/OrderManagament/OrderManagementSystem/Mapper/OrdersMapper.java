package com.example.OrderManagament.OrderManagementSystem.Mapper;

import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersRequest;
import com.example.OrderManagament.OrderManagementSystem.DTO.OrdersResponse;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;
@UtilityClass
public class OrdersMapper {
    public  Orders toEntity(OrdersRequest req) {
        if (req == null) return null;
        Orders order=new Orders();

        order.setOrderDate(LocalDate.now());
        order.setAmount(req.getAmount());
        order.setStatus(req.getStatus());
        order.setPaymentMethod(req.getPaymentMethod());


        return order;
    }
public OrdersResponse toResponse(Orders order) {
    if (order == null) return null;

    OrdersResponse res = new OrdersResponse();
    res.setOrderId(order.getOrderId());
    res.setOrderDate(LocalDate.now());
    res.setAmount(order.getAmount());
    res.setStatus(order.getStatus());
    res.setPaymentMethod(order.getPaymentMethod());
    res.setProducts(order.getProducts());
    return res;
}
}
