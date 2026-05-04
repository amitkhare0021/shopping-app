package com.shppping.payment_service.service;

import com.shppping.payment_service.entity.PaymentEntity;
import com.shppping.payment_service.kafka.producer.KafkaProducerService;
import com.shppping.payment_service.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public PaymentEntity savePayment(PaymentEntity paymentDetails) {
        paymentDetails.setId(UUID.randomUUID().toString());
        paymentDetails.setCreatedBy("ADMIN");
        paymentDetails.setCreatedOn(Instant.now());
        paymentDetails.setModifiedBy("ADMIN");
        paymentDetails.setModifiedOn(Instant.now());

        PaymentEntity response =  paymentRepository.save(paymentDetails);
        //produce kafka message to send notification.
        String message = "User: "+ paymentDetails.getUserId()+ ", Order: "
                + paymentDetails.getOrderId()+ ", Amount: "+ paymentDetails.getAmount();

        kafkaProducerService.sendMessage("payment_notification",message );



         return response;
    }

}
