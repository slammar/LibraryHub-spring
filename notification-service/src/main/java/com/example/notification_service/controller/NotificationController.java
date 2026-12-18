package com.example.notification_service.controller;

import com.example.notification_service.entity.Notification;
import com.example.notification_service.service.IServiceNotification;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@AllArgsConstructor
public class NotificationController {
    private final IServiceNotification iServiceNotification;
    @GetMapping
    public List<Notification> all() {
        return iServiceNotification.findAll();
    }
    @GetMapping("/user/{userId}")
    public List<Notification> byUser(@PathVariable Integer userId) {
        return iServiceNotification.findByUserId(userId);
    }

}
