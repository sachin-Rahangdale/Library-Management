package com.example.Library.Management.controller;


import com.example.Library.Management.dto.BookRequestDto;
import com.example.Library.Management.dto.BookResponseDto;
import com.example.Library.Management.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    // 🔹 ADD BOOK
    @PostMapping("/add")
    public ResponseEntity<BookResponseDto> addBook(
            @RequestBody BookRequestDto dto) {

        BookResponseDto response = bookService.addBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 🔹 GET BOOK BY ID
    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponseDto> getBookById(
            @PathVariable int bookId) {

        return ResponseEntity.ok(bookService.getBookById(bookId));
    }

    // 🔹 GET ALL BOOKS
    @GetMapping("/getAll")
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // 🔹 DELETE BOOK
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable int bookId) {
        bookService.deleteBookById(bookId);
        return ResponseEntity.noContent().build();
    }
}
