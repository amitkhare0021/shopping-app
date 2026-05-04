package com.shppping.order_service.client;


import com.shppping.order_service.dto.PaymentDto;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "payment-service", url = "http://localhost:8084/payment-service")
public interface PaymentClient {

    @PostMapping("/payment")
        ResponseEntity<PaymentDto> savePayment(@RequestBody PaymentDto paymentDetails);
}
