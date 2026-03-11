package com.example.demo.controller;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.entity.Book;
import com.example.demo.service.IBookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@AllArgsConstructor
public class BookController {

    private final IBookService IBookService;

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(
            @ModelAttribute BookCreateDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success("ok",
                IBookService.createBook(dto)
        ));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success("ok",
                IBookService.updateBook(id, dto)
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("ok",
                IBookService.getBookById(id)
        ));
    }
}