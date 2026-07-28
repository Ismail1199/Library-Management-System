package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.CreateBookRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateBookResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.SearchBookResponseDTO;
import com.ismail.LibraryManagementSystem.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public CreateBookResponseDTO createBook(
            @Valid @RequestBody CreateBookRequestDTO dto) {

        return service.createBook(dto);
    }

    @GetMapping("/search/title")
    public List<SearchBookResponseDTO> searchByTitle(
            @RequestParam String title) {

        return service.searchByTitle(title);
    }

    @GetMapping("/search/author")
    public List<SearchBookResponseDTO> searchByAuthor(
            @RequestParam String author) {

        return service.searchByAuthor(author);
    }

    @GetMapping("/search/genre")
    public List<SearchBookResponseDTO> searchByGenre(
            @RequestParam String genre) {

        return service.searchByGenre(genre);
    }
}