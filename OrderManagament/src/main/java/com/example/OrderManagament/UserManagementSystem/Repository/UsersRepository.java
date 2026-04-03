package com.example.OrderManagament.UserManagementSystem.Repository;

import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users,Integer> {
}
