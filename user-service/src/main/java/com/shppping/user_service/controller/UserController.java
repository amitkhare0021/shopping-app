package com.shppping.user_service.controller;


import com.shppping.user_service.UserEntity;
import com.shppping.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserEntity> saveUser(@RequestBody UserEntity user){
        UserEntity response =   userService.saveUser(user);
        return  ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<UserEntity> getUserById(@RequestParam String id){
        UserEntity response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserEntity>> getAllUserDetails(){
        List<UserEntity> response =  userService.getAllUserDetails();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUserById(@RequestParam String id){
        userService.deleteUserById(id);
        return ResponseEntity.ok(null);
    }

    @PutMapping
    public ResponseEntity<UserEntity> updateUser(@RequestBody UserEntity user){
        UserEntity response = userService.updateUser(user);
        return ResponseEntity.ok(response);
    }

}
