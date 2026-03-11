package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class BookUpdateStockDTO {

    @Min(0)
    private Integer stock;
}