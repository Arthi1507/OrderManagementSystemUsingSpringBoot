package com.example.OrderManagament.UserManagementSystem.ServiceInterface;

import com.example.OrderManagament.UserManagementSystem.DTO.UsersRequest;
import com.example.OrderManagament.UserManagementSystem.DTO.UsersResponse;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface UsersServiceInterface  {
    public UsersResponse saveAllUser(UsersRequest dto);
    public Users getUser(int userid);
    public UsersResponse updateUser(@RequestParam int userid, @RequestBody UsersRequest req);
    public Users userGet(int id);
}
