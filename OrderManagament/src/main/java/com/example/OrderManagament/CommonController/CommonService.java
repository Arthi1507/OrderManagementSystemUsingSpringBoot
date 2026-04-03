package com.example.OrderManagament.CommonController;

import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import com.example.OrderManagament.AddressmanagementSystem.Repository.AddressRepository;
import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import com.example.OrderManagament.OrderManagementSystem.Repository.OrdersRepository;
import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import com.example.OrderManagament.ProductManagementSystem.Repository.ProductRepository;
import com.example.OrderManagament.UserManagementSystem.DTO.UsersResponse;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import com.example.OrderManagament.UserManagementSystem.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommonService implements CommonServiceInterface{
    @Autowired
    UsersRepository repository;
    @Autowired
    OrdersRepository repository1;
    @Autowired
    AddressRepository repository2;
    @Autowired
    ProductRepository repository3;



    @Override
    public Address linkUserAndAddress(int userId, int addressId) {
        Users users=    repository.findById(userId).orElseThrow(()->new RuntimeException("UserId is not Found"));
        Address address= repository2.findById(addressId).orElseThrow(() -> new RuntimeException("address id is not Found****"));
        users.setAddress(address);
        address.setUser(users);
        repository.save(users);
        repository2.save(address);

        return address;
    }

    @Override
    public Orders OrderWithProduct(int orderId, int productId) {
        Orders orders=  repository1.findById(orderId).orElseThrow(() -> new RuntimeException("not found !!!!!"));
        Product products= repository3.findById(productId).orElseThrow(() -> new RuntimeException("not found !!!!!"));
        List<Product> products1 = orders.getProducts();
        products1.add(products);
        List<Orders> orders1=     products.getOrders();
        orders1.add(orders);
        repository1.save(orders);
        repository3.save(products);
        return orders;
    }
    @Override
    public Orders saveUserWithOrders(int userId, int orderId) {

        Users users = repository.findById(userId).orElseThrow(() -> new RuntimeException("UserId is not Found"));
        Orders orders = repository1.findById(orderId).orElseThrow(() -> new RuntimeException("UserId is not Found"));
        List<Orders> addlist = users.getOrders();
        users.setOrders(addlist);
        orders.setUser(users);
        repository.save(users);
        repository1.save(orders);

        return orders;
    }
}
