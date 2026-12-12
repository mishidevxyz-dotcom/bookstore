package com.wbt.inventory.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wbt.inventory.dto.BookResponse;
import com.wbt.inventory.service.BookService;

@RestController
@RequestMapping(path = {"/api/books"})
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    // add documentation for the endpoint
    /**
     * Get all books with pagination and sorting options.
     *
     * @param page the page number (default is 0)
     * @param size the number of items per page (default is 10)
     * @param sort the sorting criteria (default is "id")
     * @return a list of book responses
     */
    public List<BookResponse> getAllBooks(int page, int size, String sort) {
        return this.bookService.getAllBooks(page, size, sort);
    }
}
