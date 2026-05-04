package com.shppping.user_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user")
public class UserEntity {

    @Id
    private  String id;
    private  String name;
    private String  email;
    private String phone;
    private String city;

    private Instant createdOn;
    private  String createdBy;
    private  Instant modifiedOn;
    private  String modifiedBy;

}
