package com.shppping.user_service.service;

import com.shppping.user_service.UserEntity;
import com.shppping.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public UserEntity getUserById(String id) {
        Optional<UserEntity> response =  userRepository.findById(id);
        if(response.isPresent())
        {
            return  response.get();
        }
        else {
            throw new RuntimeException("Id does not exist: "+id);
        }
    }

    public List<UserEntity> getAllUserDetails() {
        return userRepository.findAll();
    }


    public void deleteUserById(String id) {
        userRepository.deleteById(id);
    }


    public UserEntity saveUser(UserEntity user) {
        user.setId(UUID.randomUUID().toString());
        user.setCreatedBy("ADMIN");
        user.setModifiedBy("ADMIN");
        user.setCreatedOn(Instant.now());
        user.setModifiedOn(Instant.now());
        UserEntity response =  userRepository.save(user);
        return response;
    }



    public UserEntity updateUser(UserEntity user) {
        Optional<UserEntity>  optionalUser = userRepository.findById(user.getId());

        if (optionalUser.isPresent()){
            UserEntity existingUser = optionalUser.get();
            existingUser.setCity(user.getCity());
            existingUser.setEmail(user.getEmail());
            existingUser.setPhone(user.getPhone());
            existingUser.setName(user.getName());
            existingUser.setModifiedOn(Instant.now());
            existingUser.setModifiedBy("ADMIN");
            UserEntity response =  userRepository.save(existingUser);
            return response;
        }
        else {
            throw new RuntimeException("User does not exist: "+user.getId());
        }

    }
}
