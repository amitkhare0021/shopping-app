package com.shppping.payment_service.controller;

import com.shppping.payment_service.entity.PaymentEntity;
import com.shppping.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PaymentController {

    @Autowired
    public PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<PaymentEntity> savePayment(@RequestBody PaymentEntity paymentDetails){
        PaymentEntity response = paymentService.savePayment(paymentDetails);

        return  ResponseEntity.ok(response);
    }

}
