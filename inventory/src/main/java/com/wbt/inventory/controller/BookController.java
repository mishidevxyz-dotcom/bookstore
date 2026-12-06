package com.wbt.inventory.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wbt.inventory.dto.BookResponse;
import com.wbt.inventory.service.BookService;

@RestController
@RequestMapping(path = {"/api/v1/books"})
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> getAllBooks(int page, int size, String sort) {
        return this.bookService.getAllBooks(page, size, sort);
    }
}
