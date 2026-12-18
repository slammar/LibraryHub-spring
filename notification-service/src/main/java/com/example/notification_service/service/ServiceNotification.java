package com.example.notification_service.service;

import com.example.notification_service.entity.Notification;
import com.example.notification_service.event.LoanEvent;
import com.example.notification_service.repository.NotificationRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@AllArgsConstructor
public class ServiceNotification implements IServiceNotification{
    private final NotificationRepository repository;
    @Override
    public Notification create_notification(LoanEvent event) {
        Notification n = new Notification();
        n.setUserId(event.getUserId());
        n.setLoanId(event.getLoanId());
        n.setMessage("Loan #" + event.getLoanId() + ": book " + event.getBookId()
                + " borrowed by user " + event.getUserId() + ", due on " + event.getDueDate());
        n.setCreatedAt(LocalDateTime.now());
        return repository.save(n);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Notification> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Notification> findByUserId(Integer userId) {
        return repository.findByUserId(userId);
    }
}
