package com.example.loan_service.event;

import com.example.loan_service.config.RabbitConfig;
import com.example.loan_service.dto.LoanDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Component
@AllArgsConstructor
@Slf4j
public class LoanEventPublisher {
    private final RabbitTemplate rabbitTemplate;

    public void publishLoanCreated(LoanDTO loan) {
        LoanEvent event = new LoanEvent(loan.getId(), loan.getUserId(), loan.getBookId(), loan.getDueDate());
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, event);
            log.info("LoanCreated event published for loan {}", loan.getId());
        } catch (AmqpException e) {
            log.error("Could not publish LoanCreated event for loan {}", loan.getId(), e);
        }
    }
}
