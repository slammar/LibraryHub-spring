package com.example.loan_service.service;

import com.example.loan_service.client.BookClient;
import com.example.loan_service.dto.LoanDTO;
import com.example.loan_service.entity.Loan;
import com.example.loan_service.event.LoanEventPublisher;
import com.example.loan_service.mapper.LoanMapper;
import com.example.loan_service.repository.LoanRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
@Service
@AllArgsConstructor
public class ServiceLoan implements IServiceLoan{

    private final LoanRepository repository;
    private final LoanMapper mapper;
    private final BookClient bookClient;
    private final LoanEventPublisher publisher;   // avec les autres champs final

    @Override
    @Transactional(readOnly = true)
    public List<LoanDTO> findAll() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LoanDTO findById(Integer id) {
        return mapper.toDTO(getOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDTO> findByUserId(Integer userId) {
        return repository.findByUserId(userId).stream().map(mapper::toDTO).toList();
    }

    @Override
    public LoanDTO create_loan(LoanDTO dto) {
        bookClient.borrow(dto.getBookId());          // appel synchrone

        LoanDTO saved;
        try {
            Loan loan = new Loan();
            loan.setUserId(dto.getUserId());
            loan.setBookId(dto.getBookId());
            loan.setLoanDate(LocalDate.now());
            loan.setDueDate(LocalDate.now().plusDays(14));
            loan.setStatus("BORROWED");
            saved = mapper.toDTO(repository.save(loan));
        } catch (RuntimeException e) {
            bookClient.giveBack(dto.getBookId());
            throw e;
        }

        publisher.publishLoanCreated(saved);         // message asynchrone
        return saved;
    }

//    @Override
//    public LoanDTO create_loan(LoanDTO dto) {
//        bookClient.borrow(dto.getBookId());
//        LoanDTO saved;
//        try {
//            Loan loan = new Loan();
//            loan.setUserId(dto.getUserId());
//            loan.setBookId(dto.getBookId());
//            loan.setLoanDate(LocalDate.now());
//            loan.setDueDate(LocalDate.now());
//            loan.setStatus("BORROWED");
//            return mapper.toDTO(repository.save(loan));
//        }catch (RuntimeException e){
//            bookClient.giveBack(dto.getBookId());
//            throw  e;
//        }
//        publisher.publishLoanCreated(saved);         // message asynchrone
//        return saved;
//    }

    @Override
    public LoanDTO return_loan(Integer id) {
        Loan loan = getOrThrow(id);
        if ("RETURNED".equals(loan.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Loan already returned");
        }
        bookClient.giveBack(loan.getBookId());
        loan.setReturnDate(LocalDate.now());
        loan.setStatus("RETURNED");
        return mapper.toDTO(repository.save(loan));
    }


    private Loan getOrThrow(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Loan not found: " + id));
    }
}
