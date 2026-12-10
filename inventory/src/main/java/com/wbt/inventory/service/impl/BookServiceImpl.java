package com.wbt.inventory.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wbt.inventory.dto.BookResponse;
import com.wbt.inventory.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Override
    public List<BookResponse> getAllBooks(int page, int size, String sort) {
        throw new UnsupportedOperationException("Unimplemented method 'getAllBooks'");
    }
    
}
