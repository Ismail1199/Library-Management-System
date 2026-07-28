package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.auth.UserProfileResponseDTO;
import org.springframework.security.core.Authentication;
import com.ismail.LibraryManagementSystem.dto.request.RegisterUserRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.RegisterUserResponseDTO;
import com.ismail.LibraryManagementSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDTO> register(
            @Valid @RequestBody RegisterUserRequestDTO dto){

        RegisterUserResponseDTO response = service.register(dto);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponseDTO> me(
            Authentication authentication){

        return ResponseEntity.ok(

                service.getCurrentUser(
                        authentication.getName()
                )

        );

    }
}