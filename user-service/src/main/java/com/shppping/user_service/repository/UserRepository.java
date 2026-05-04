package com.shppping.user_service.repository;

import com.shppping.user_service.UserEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserRepository  extends JpaRepository<UserEntity,String>{
}
