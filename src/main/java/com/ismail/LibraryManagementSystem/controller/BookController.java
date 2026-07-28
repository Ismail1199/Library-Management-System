package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.CreateBookRequestDTO;
import com.ismail.LibraryManagementSystem.dto.request.UpdateBookRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.BookDetailsResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateBookResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.SearchBookResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.UpdateBookResponseDTO;
import com.ismail.LibraryManagementSystem.entity.Book;
import com.ismail.LibraryManagementSystem.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<CreateBookResponseDTO> createBook(
            @Valid @RequestBody CreateBookRequestDTO dto){

        CreateBookResponseDTO response = service.createBook(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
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

    @GetMapping
    public List<Book> getAllBooks(){

        return service.getAllBooks();

    }

    @GetMapping("/{id}")
    public BookDetailsResponseDTO getBookById(
            @PathVariable Long id){

        return service.getBookById(id);

    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateBookResponseDTO> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookRequestDTO dto){

        return ResponseEntity.ok(
                service.updateBook(id,dto)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(
            @PathVariable Long id){

        service.deleteBook(id);

        return ResponseEntity.ok(
                "Book deleted successfully"
        );

    }

}