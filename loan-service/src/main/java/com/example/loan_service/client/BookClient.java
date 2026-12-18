package com.example.loan_service.client;

import com.example.loan_service.dto.BookDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class BookClient {
    private final RestClient restClient;

    public BookClient(@Value("${book-service.url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public BookDTO borrow(Integer bookId) {
        return call("/api/books/{id}/borrow", bookId);
    }
    public BookDTO giveBack(Integer bookId) {
        return call("/api/books/{id}/return", bookId);
    }

    private BookDTO call(String uri, Integer bookId) {
        try {
            return restClient.patch()
                    .uri(uri, bookId)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (req, res) -> {
                        throw new ResponseStatusException(res.getStatusCode(),
                                "book-service error for book " + bookId);
                    })
                    .body(BookDTO.class);
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "book-service is unavailable");
        }
    }
}
