package com.shppping.notification_service.service;


import com.shppping.notification_service.entity.NotificationEntity;
import com.shppping.notification_service.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.Instant;
import java.util.UUID;

@Service
@RequestMapping("/notification")
public class NotificationService {

    @Autowired
     private NotificationRepository notificationRepository;

    @PostMapping
    public void saveNotification( String content){
        NotificationEntity notificationEntity = new NotificationEntity();

        notificationEntity.setId(UUID.randomUUID().toString());
        notificationEntity.setCreatedBy("ADMIN");
        notificationEntity.setModifiedOn(Instant.now());
        notificationEntity.setModifiedBy("ADMIN");
        notificationEntity.setCreatedOn(Instant.now());
        notificationEntity.setContent(content);
        notificationRepository.save(notificationEntity);
    }





}
