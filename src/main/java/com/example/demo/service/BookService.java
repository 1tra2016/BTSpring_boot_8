package com.example.demo.service;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.entity.Book;

import java.io.IOException;

public interface BookService {
    Book createBook(BookCreateDTO dto) throws IOException;
}
