package com.example.Library.Management.service;

import com.example.Library.Management.dto.BookRequestDto;
import com.example.Library.Management.dto.BookResponseDto;
import com.example.Library.Management.exception.AuthorNotFoundException;
import com.example.Library.Management.exception.BookNotFoundException;
import com.example.Library.Management.model.Author;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.repository.AuthorRepo;
import com.example.Library.Management.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService{
    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    // 🔹 Mapper
    private BookResponseDto mapToResponse(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setBookId(book.getBookId());
        dto.setName(book.getName());
        dto.setPages(book.getPages());
        dto.setAuthorName(book.getAuthor().getName());
        return dto;
    }

    // 🔹 ADD BOOK
    public BookResponseDto addBook(BookRequestDto dto) {

        Author author = authorRepo.findById(dto.getAuthorId()).orElseThrow(() ->
                new AuthorNotFoundException(
                        "Author not found with id " + dto.getAuthorId()));

        Book book = new Book();
        book.setName(dto.getName());
        book.setPages(dto.getPages());
        book.setAuthor(author);

        Book saved = bookRepo.save(book);
        return mapToResponse(saved);
    }

    // 🔹 GET BOOK BY ID
    public BookResponseDto getBookById(int bookId) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with id " + bookId));

        return mapToResponse(book);
    }

    // 🔹 GET ALL BOOKS
    public List<BookResponseDto> getAllBooks() {
        return bookRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 DELETE BOOK
    public void deleteBookById(int bookId) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with id " + bookId));

        bookRepo.delete(book);
    }
}
