package com.shppping.order_service.service;

import com.shppping.order_service.client.PaymentClient;
import com.shppping.order_service.dto.PaymentDto;
import com.shppping.order_service.entity.OrderEntity;
import com.shppping.order_service.enums.PaymentStatus;
import com.shppping.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentClient paymentClient;


    public OrderEntity placeOrder(OrderEntity orderDetails) {
        String orderId  = UUID.randomUUID().toString();

        processPayment(orderDetails,orderId);
        OrderEntity response = saveOrder(orderDetails, orderId);
        return response;
    }

    private void processPayment(OrderEntity orderDetails, String orderId){
        // PROCESS PAYMENT
        PaymentDto paymentDto = new PaymentDto();
        paymentDto.setOrderId(orderId);
        paymentDto.setAmount(orderDetails.getAmount());
        paymentDto.setStatus(PaymentStatus.SUCCESS);
        paymentDto.setUserId(orderDetails.getUserId());
        paymentClient.savePayment(paymentDto);
    }

    private  OrderEntity saveOrder(OrderEntity orderDetails, String orderId){
        // SAVE IN ORDER TABLE
        orderDetails.setId(orderId);
        orderDetails.setCreatedBy("ADMIN");
        orderDetails.setModifiedBy("ADMIN");
        orderDetails.setCreatedOn(Instant.now());
        orderDetails.setModifiedOn(Instant.now());
        return orderRepository.save(orderDetails);
    }

}
