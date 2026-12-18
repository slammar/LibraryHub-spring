package com.example.book_service.controller;

import com.example.book_service.dto.BookDTO;
import com.example.book_service.service.IServiceBook;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@AllArgsConstructor
public class BookController {
    private final IServiceBook  iServiceBook;

    @GetMapping
    public List<BookDTO> all(){
        return iServiceBook.findAll();
    }
    @GetMapping("/{id}")
    public BookDTO getById(@PathVariable Integer id){
        return iServiceBook.findById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public BookDTO create(@Valid @RequestBody BookDTO dto){
        return iServiceBook.create_book(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        iServiceBook.delete_book(id);
    }
    @PatchMapping("/{id}/borrow")
    public BookDTO borrow(@PathVariable Integer id){
       return iServiceBook.borrow_book(id);
    }
    @PatchMapping("/{id}/return")
    public BookDTO giveBack(@PathVariable Integer id){
        return iServiceBook.return_book(id);
    }
}
