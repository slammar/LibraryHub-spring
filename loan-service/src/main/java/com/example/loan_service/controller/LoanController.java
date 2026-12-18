package com.example.loan_service.controller;

import com.example.loan_service.dto.LoanDTO;
import com.example.loan_service.service.IServiceLoan;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@AllArgsConstructor
public class LoanController {
    private final IServiceLoan iServiceLoan;

    @GetMapping
    public List<LoanDTO> all(){
        return iServiceLoan.findAll();
    }
    @GetMapping("{id}")
    public LoanDTO getById(@PathVariable Integer id){
        return iServiceLoan.findById(id);
    }
    @GetMapping("/user/{userId}")
    public List<LoanDTO> byUser(@PathVariable Integer userId) {
        return iServiceLoan.findByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanDTO create(@Valid @RequestBody LoanDTO dto) {
        return iServiceLoan.create_loan(dto);
    }

    @PutMapping("/{id}/return")
    public LoanDTO giveBack(@PathVariable Integer id) {
        return iServiceLoan.return_loan(id);
    }
}
