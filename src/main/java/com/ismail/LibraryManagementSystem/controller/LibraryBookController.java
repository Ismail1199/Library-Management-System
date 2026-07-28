package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.AddBookToLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.service.LibraryBookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libraries")
public class LibraryBookController {

    private final LibraryBookService service;

    public LibraryBookController(
            LibraryBookService service) {

        this.service = service;
    }

    @PostMapping("/{libraryId}/books/{bookId}")
    public String addBookToLibrary(

            @PathVariable Long libraryId,

            @PathVariable Long bookId,

            @Valid
            @RequestBody
            AddBookToLibraryRequestDTO dto){

        return service.addBookToLibrary(
                libraryId,
                bookId,
                dto
        );

    }

}