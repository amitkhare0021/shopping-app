package com.shppping.product_service.entity;


import com.shppping.product_service.enums.GenderType;
import com.shppping.product_service.enums.ProductType;
import lombok.Data;

import javax.persistence.*;
import java.time.Instant;

@Data
@Table(name = "Product")
@Entity
public class ProductEntity {

    @Id
    private  String id;
    private String name;
    private double price;

    @Enumerated(EnumType.STRING)
    private GenderType gender;

    @Enumerated(EnumType.STRING)
    private ProductType type;

    private Instant createdOn;
    private  String createdBy;
    private  Instant modifiedOn;
    private  String modifiedBy;

}
