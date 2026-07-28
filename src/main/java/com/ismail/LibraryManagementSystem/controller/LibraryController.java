package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.CreateLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateLibraryResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.LibraryDetailsResponseDTO;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.dto.response.LibraryInventoryResponseDTO;

import java.util.List;

import java.util.List;

@RestController
@RequestMapping("/libraries")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CreateLibraryResponseDTO> createLibrary(
            @Valid @RequestBody CreateLibraryRequestDTO dto){

        CreateLibraryResponseDTO response = service.createLibrary(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Library>> getAllLibraries() {

        return ResponseEntity.ok(
                service.getAllLibraries()
        );

    }
    @GetMapping("/{id}")
    public LibraryDetailsResponseDTO getLibraryById(
            @PathVariable Long id){

        return service.getLibraryById(id);

    }

    @GetMapping("/{id}/books")
    public ResponseEntity<List<LibraryInventoryResponseDTO>> getBooksInLibrary(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getBooksInLibrary(id)
        );

    }

}