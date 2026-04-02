package com.example.OrderManagament.UserManagementSystem.Controller;


import com.example.OrderManagament.UserManagementSystem.DTO.UsersRequest;
import com.example.OrderManagament.UserManagementSystem.DTO.UsersResponse;
import com.example.OrderManagament.UserManagementSystem.Entity.Users;
import com.example.OrderManagament.UserManagementSystem.Repository.UsersRepository;
import com.example.OrderManagament.UserManagementSystem.Service.UsersService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UsersController {
    @Autowired
    UsersService usersService;
    @Autowired
    UsersRepository repository;

    @PostMapping("/saveU")
    public UsersResponse saveUser(@RequestBody UsersRequest req) {

        return usersService.saveAllUser(req);
    }

    // get method
    @GetMapping("/get")
    public Users FindAllUsers(@RequestParam int userid) {
        return usersService.getUser(userid);
    }

    // update
    @PutMapping("/UserUpdate")
    public UsersResponse usersResponse(int userid, UsersRequest req) {
        return usersService.updateUser(userid, req);
    }

    // used  pagination
    @GetMapping("/getAll")

    public Page<Users> getAllUser(@RequestParam int pageNo, @RequestParam int size) {
        PageRequest page = PageRequest.of(pageNo, size);
        return repository.findAll(page);
    }

//    @GetMapping("getMapping")
//    public ResponseEntity<String> userGetAll(@RequestParam int id) {
//         try{
//             usersService.userGet(id);
//         } catch (Exception e) {
//             String message = e.getMessage();
//               return  new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
//         }
//         return  new ResponseEntity<>("User id is valid",HttpStatus.FOUND);
//    }
//        @GetMapping("getMapping")
//        public ResponseEntity<UsersResponse> userGetAll ( @RequestParam int id){
//            try {
//                Users response = usersService.userGet(id);
//                return new ResponseEntity<>(response, HttpStatus.OK);
//            } catch (Exception e) {
//                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
//            }
//        }

    }

