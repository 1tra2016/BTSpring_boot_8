package com.example.demo.service.impl;

import com.example.demo.dto.request.BorrowCreateDTO;
import com.example.demo.entity.Borrow;
import com.example.demo.repository.BorrowRepository;
import com.example.demo.service.IBorrowService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BorrowServiceImpl implements IBorrowService {
    private final BorrowRepository repos;

    @Override
    public Borrow createBorrow(BorrowCreateDTO dto){
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());
        return repos.save(borrow);
    }
}
