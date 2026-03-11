package com.example.demo.controller;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@AllArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public Book createBook(@ModelAttribute BookCreateDTO dto) throws IOException {
        return bookService.createBook(dto);
    }
}