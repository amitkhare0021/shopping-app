package com.shppping.order_service.entity;


import com.shppping.order_service.enums.OrderStatus;
import lombok.Data;
import org.apache.catalina.authenticator.SavedRequest;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.Instant;

@Data
@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    private  String id;

    @NotNull
    private String productId;

    @Min(1)
    private double amount;

    @NotNull
    private  String  userId;

    @NotNull
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Instant createdOn;
    private  String createdBy;
    private  Instant modifiedOn;

    private  String modifiedBy;
}
