package com.example.Library.Management.service;

import com.example.Library.Management.dto.AuthorRequestDto;
import com.example.Library.Management.dto.AuthorResponseDto;
import com.example.Library.Management.exception.AuthorNotFoundException;
import com.example.Library.Management.model.Author;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class AuthorService {

    @Autowired
    private AuthorRepo authorRepo;

    // 🔹 ADD AUTHOR
    public AuthorResponseDto addAuthor(AuthorRequestDto dto) {

        Author author = new Author();
        author.setName(dto.getName());
        author.setEmail(dto.getEmail());

        Author saved = authorRepo.save(author);
        return mapToResponse(saved);
    }

    // 🔹 GET AUTHOR BY ID
    public AuthorResponseDto getAuthorById(int authId) {

        Author author = authorRepo.findById(authId)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with id " + authId));

        return mapToResponse(author);
    }

    // 🔹 GET ALL AUTHORS
    public List<AuthorResponseDto> getAllAuthors() {

        return authorRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 DELETE AUTHOR
    public void deleteAuthorById(int authId) {

        Author author = authorRepo.findById(authId)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with id " + authId));

        authorRepo.delete(author);
    }

    // 🔹 MAPPER
    private AuthorResponseDto mapToResponse(Author author) {

        AuthorResponseDto dto = new AuthorResponseDto();
        dto.setAuthId(author.getAuthId());
        dto.setName(author.getName());
        dto.setEmail(author.getEmail());

        // sirf book names
        List<String> bookNames = author.getBook()
                .stream()
                .map(Book::getName)
                .collect(Collectors.toList());

        dto.setBooks(bookNames);
        return dto;
    }
}
