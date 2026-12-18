package com.example.book_service.mapper;

import com.example.book_service.dto.BookDTO;
import com.example.book_service.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public Book toEntity(BookDTO dto) {
        if (dto == null) {
            return null;
        }
        Book b = new Book();
        b.setId(dto.getId());
        b.setTitle(dto.getTitle());
        b.setAuthor(dto.getAuthor());
        b.setIsbn(dto.getIsbn());
        b.setStock(dto.getStock());
        return b;
    }

    public BookDTO toDTO(Book book) {
        if (book == null) {
            return null;
        }
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setStock(book.getStock());
        return dto;
    }

}
