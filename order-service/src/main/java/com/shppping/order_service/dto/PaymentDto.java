package com.shppping.order_service.dto;

import com.shppping.order_service.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PaymentDto {

    @NotNull
    private String orderId;

    @NotNull
    private PaymentStatus status;

    @Min(1)
    private double amount;

    @NotNull
    private String userId;
}
