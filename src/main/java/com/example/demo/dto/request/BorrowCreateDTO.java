package com.example.demo.dto.request;

import com.example.demo.validation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BorrowCreateDTO {

    @NotBlank
    private String username;

    @ExistingBookId
    private Long bookId;

}