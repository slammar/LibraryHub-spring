package com.example.notification_service.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LoanEvent {
    private Integer loanId;
    private Integer userId;
    private Integer bookId;
    private LocalDate dueDate;
}
