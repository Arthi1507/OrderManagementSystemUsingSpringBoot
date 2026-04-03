package com.example.OrderManagament.CommonController;

import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import org.springframework.web.bind.annotation.RequestParam;

public interface CommonServiceInterface {

    public Address linkUserAndAddress(int userId, int addressId);
    public Orders OrderWithProduct(  int orderId, int productId);
    public Orders saveUserWithOrders(int  userId, int orderId);
}
