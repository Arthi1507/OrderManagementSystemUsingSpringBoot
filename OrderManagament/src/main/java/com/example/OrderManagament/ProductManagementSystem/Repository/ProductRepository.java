package com.example.OrderManagament.ProductManagementSystem.Repository;

import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
