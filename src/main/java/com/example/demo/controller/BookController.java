package com.example.demo.controller;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@AllArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(
            @ModelAttribute BookCreateDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success("ok",
                bookService.createBook(dto)
        ));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success("ok",
                bookService.updateBook(id, dto)
        ));
    }
}