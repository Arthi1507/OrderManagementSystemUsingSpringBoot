package com.example.OrderManagament.AddressmanagementSystem.Repository;

import com.example.OrderManagament.AddressmanagementSystem.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {
}
