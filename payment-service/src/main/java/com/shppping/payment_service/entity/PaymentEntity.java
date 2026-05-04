package com.shppping.payment_service.entity;

import com.shppping.payment_service.enums.PaymentStatus;
import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.Instant;

@Data
@Table
@Entity(name = "payment")
public class PaymentEntity {

    @Id
    private  String id;

    @NotNull
    private String orderId;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Min(1)
    private double amount;

    @NotNull
    private String userId;

    private Instant createdOn;
    private  String createdBy;
    private  Instant modifiedOn;
    private  String modifiedBy;



}
