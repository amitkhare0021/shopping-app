package com.shppping.notification_service.entity;


import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Data
@Entity
@Table(name = "notification")
public class NotificationEntity {
    @Id
    private  String id;
    private  String  content;
    private  Instant createdOn;
    private  String createdBy;
    private  Instant modifiedOn;
    private  String modifiedBy;
}
