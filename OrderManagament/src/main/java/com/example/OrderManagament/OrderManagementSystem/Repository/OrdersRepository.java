package com.example.OrderManagament.OrderManagementSystem.Repository;

import com.example.OrderManagament.OrderManagementSystem.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders,Integer> {

}
