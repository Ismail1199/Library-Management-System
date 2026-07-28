package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.CreateLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateLibraryResponseDTO;
import com.ismail.LibraryManagementSystem.service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libraries")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @PostMapping
    public CreateLibraryResponseDTO createLibrary(
            @Valid @RequestBody CreateLibraryRequestDTO dto){

        return service.createLibrary(dto);
    }

}