package com.example.demo.service;

import com.example.demo.dto.request.BorrowCreateDTO;
import com.example.demo.entity.Borrow;
import org.springframework.stereotype.Service;

@Service
public interface IBorrowService {
    Borrow createBorrow(BorrowCreateDTO dto);
}
