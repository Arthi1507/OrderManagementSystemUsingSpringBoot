package com.example.OrderManagament.UserManagementSystem.Mapper;

import com.example.OrderManagament.UserManagementSystem.DTO.UsersRequest;
import com.example.OrderManagament.UserManagementSystem.DTO.UsersResponse;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UsersMapper {
    // Dto -> Entity
    public Users toEntity(UsersRequest dto){
        Users user=new Users();
        user.setUserName(dto.getUserName());
        user.setUserNumber(dto.getUserNumber());
        user.setUserEmail(dto.getUserEmail());


        return  user;

    }
    // Entity  -> DTo
    public UsersResponse toDto(Users uses){
        UsersResponse userRes =new UsersResponse();
        userRes.setUserId(uses.getUserId());
        userRes.setUserName(uses.getUserName());
        userRes.setUserNumber(uses.getUserNumber());
        userRes.setUserEmail(uses.getUserEmail());

        userRes.setAddress(uses.getAddress());
        userRes.setOrders(uses.getOrders());

        return  userRes;

    }
}
