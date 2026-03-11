package com.example.demo.controller;

import com.example.demo.dto.request.BorrowCreateDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.entity.Borrow;
import com.example.demo.service.IBorrowService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@AllArgsConstructor
public class BorrowController {

    private final IBorrowService borrowService;

    @PostMapping
    public ResponseEntity<ApiResponse<Borrow>> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {

        return ResponseEntity.ok(ApiResponse.success("ok",
                borrowService.createBorrow(dto)
        ));
    }
}