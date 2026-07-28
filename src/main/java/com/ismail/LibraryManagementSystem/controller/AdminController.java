package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.CreateLibrarianRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.RegisterUserResponseDTO;
import com.ismail.LibraryManagementSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService service;

    public AdminController(UserService service) {
        this.service = service;
    }

    @PostMapping("/librarians")
    public ResponseEntity<RegisterUserResponseDTO> createLibrarian(
            @Valid @RequestBody CreateLibrarianRequestDTO dto){

        RegisterUserResponseDTO response = service.createLibrarian(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}