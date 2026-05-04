package com.shppping.notification_service.kafka.consumer;

import com.shppping.notification_service.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private NotificationService notificationService;


    @KafkaListener(topics = "payment_notification", groupId = "payment_notification_group")
    public void consume(String message) {
        notificationService.saveNotification(message);
    }
}