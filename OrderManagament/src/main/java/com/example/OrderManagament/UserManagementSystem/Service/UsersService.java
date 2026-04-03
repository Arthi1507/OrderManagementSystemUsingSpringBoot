package com.example.OrderManagament.UserManagementSystem.Service;


import com.example.OrderManagament.UserManagementSystem.DTO.UsersRequest;
import com.example.OrderManagament.UserManagementSystem.DTO.UsersResponse;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import com.example.OrderManagament.UserManagementSystem.Mapper.UsersMapper;
import com.example.OrderManagament.UserManagementSystem.Repository.UsersRepository;
import com.example.OrderManagament.UserManagementSystem.ServiceInterface.UsersServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class UsersService implements UsersServiceInterface {
    @Autowired
    UsersRepository usersRepository;
    @Override
    public UsersResponse saveAllUser(UsersRequest dto) {
        Users users= UsersMapper.toEntity(dto);
        Users save= usersRepository.save(users);
        return  UsersMapper.toDto(save);
    }

    @Override
    public Users getUser(int userid) {
        Users users=   usersRepository.findById(userid).get();

        return  users;
    }
    @Override
    public UsersResponse updateUser(@RequestParam int userid, @RequestBody UsersRequest req) {

        return usersRepository.findById(userid)
                .map(user -> {


                    user.setUserName(req.getUserName());
                    user.setUserEmail(req.getUserEmail());
                    user.setUserNumber(req.getUserNumber());

                    return UsersMapper.toDto(usersRepository.save(user));
                })
                .orElse(null);
    }

    @Override
    public Users userGet(int id) {
        return   usersRepository.findById(id).orElseThrow(() -> new RuntimeException(("User id is Not Found")));

    }
}
