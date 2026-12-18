package com.example.loan_service.service;

import com.example.loan_service.dto.LoanDTO;

import java.util.List;

public interface IServiceLoan {
    List<LoanDTO> findAll();
    LoanDTO findById(Integer id);
    List<LoanDTO> findByUserId(Integer userId);
    LoanDTO create_loan(LoanDTO dto);
    LoanDTO return_loan(Integer id);
}
