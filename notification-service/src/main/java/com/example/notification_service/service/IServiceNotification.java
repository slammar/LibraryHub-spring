package com.example.notification_service.service;

import com.example.notification_service.entity.Notification;
import com.example.notification_service.event.LoanEvent;

import java.util.List;

public interface IServiceNotification {
    Notification create_notification(LoanEvent event);
    List<Notification> findAll();
    List<Notification> findByUserId(Integer userId);
}
