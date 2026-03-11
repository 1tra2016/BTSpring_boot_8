package com.example.demo.service.impl;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import com.example.demo.service.BookService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";


    public Book createBook(BookCreateDTO dto) throws IOException {

        MultipartFile file = dto.getCoverImage();

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File dest = new File(UPLOAD_DIR + fileName);
        file.transferTo(dest);

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        return bookRepository.save(book);
    }
}