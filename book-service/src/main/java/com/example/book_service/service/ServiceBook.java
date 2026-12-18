package com.example.book_service.service;

import com.example.book_service.dto.BookDTO;
import com.example.book_service.entity.Book;
import com.example.book_service.mapper.BookMapper;
import com.example.book_service.repository.BookRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@AllArgsConstructor
@Service
//@RequiredArgsConstructor
@Transactional
public class ServiceBook implements IServiceBook {
    private final BookRepository repository;
    private final BookMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<BookDTO> findAll() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookDTO findById(int id) {
        return mapper.toDTO(getOrThrow(id));
    }

    @Override
    public BookDTO create_book(BookDTO dto) {
        dto.setId(null);
        return mapper.toDTO(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public void delete_book(int id) {
        repository.delete(getOrThrow(id));
    }

    @Override
    public BookDTO borrow_book(Integer id) {
        Book b=getOrThrow(id);
            if(b.getStock()<= 0){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Not stock available for book"+id);
            }
            b.setStock(b.getStock()-1);

        return mapper.toDTO(repository.save(b));

    }

    @Override
    public BookDTO return_book(Integer id) {
        Book b=getOrThrow(id);
        b.setStock(b.getStock()+1);
        return mapper.toDTO(repository.save(b));
    }

    private Book getOrThrow(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found: " + id));
    }
}
