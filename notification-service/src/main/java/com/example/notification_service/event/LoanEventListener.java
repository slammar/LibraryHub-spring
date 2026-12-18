package com.example.notification_service.event;

import com.example.notification_service.config.RabbitConfig;
import com.example.notification_service.service.IServiceNotification;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class LoanEventListener {
    private final IServiceNotification service;

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void onLoanCreated(LoanEvent event) {
        log.info("LoanCreated event received: loan {}", event.getLoanId());
        service.create_notification(event);
    }
}
