package com.example.demo.service;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.entity.Book;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service

public interface BookService {
    Book createBook(BookCreateDTO dto);
    Book updateBook(Long id, BookUpdateStockDTO dto);
}
