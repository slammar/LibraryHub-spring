package com.example.loan_service.mapper;

import com.example.loan_service.dto.LoanDTO;
import com.example.loan_service.entity.Loan;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
    public Loan toEntity(LoanDTO dto){
        if(dto == null) return null;
        Loan l =new Loan();
        l.setId(dto.getId());
        l.setUserId(dto.getUserId());
        l.setBookId(dto.getBookId());
        l.setLoanDate(dto.getLoanDate());
        l.setDueDate(dto.getDueDate());
        l.setReturnDate(dto.getReturnDate());
        l.setStatus(dto.getStatus());
        return l;
    }
    public LoanDTO toDTO(Loan l){
        if(l==null) return null;
        LoanDTO dto = new LoanDTO();
        dto.setId(l.getId());
        dto.setUserId(l.getUserId());
        dto.setBookId(l.getBookId());
        dto.setLoanDate(l.getLoanDate());
        dto.setDueDate(l.getDueDate());
        dto.setReturnDate(l.getReturnDate());
        dto.setStatus(l.getStatus());
        return dto;
    }
}
