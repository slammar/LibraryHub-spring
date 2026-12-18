package com.example.book_service.service;

import com.example.book_service.dto.BookDTO;
import com.example.book_service.entity.Book;

import java.util.List;

public interface IServiceBook {
    List<BookDTO> findAll();
    BookDTO findById(int id);
    BookDTO create_book(BookDTO dto);
    void delete_book(int id);
    BookDTO borrow_book(Integer id);
    BookDTO return_book (Integer id);
}
