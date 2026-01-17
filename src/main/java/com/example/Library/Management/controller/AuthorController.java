package com.example.Library.Management.controller;


import com.example.Library.Management.dto.AuthorRequestDto;
import com.example.Library.Management.dto.AuthorResponseDto;
import com.example.Library.Management.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    // 🔹 ADD AUTHOR
    @PostMapping("/add")
    public ResponseEntity<AuthorResponseDto> addAuthor(
            @RequestBody AuthorRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authorService.addAuthor(dto));
    }

    // 🔹 GET AUTHOR BY ID
    @GetMapping("/{authId}")
    public ResponseEntity<AuthorResponseDto> getAuthor(
            @PathVariable int authId) {

        return ResponseEntity.ok(authorService.getAuthorById(authId));
    }

    // 🔹 GET ALL AUTHORS
    @GetMapping("/getAll")
    public ResponseEntity<List<AuthorResponseDto>> getAllAuthors() {

        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    // 🔹 DELETE AUTHOR
    @DeleteMapping("/{authId}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable int authId) {

        authorService.deleteAuthorById(authId);
        return ResponseEntity.noContent().build();
    }
}
