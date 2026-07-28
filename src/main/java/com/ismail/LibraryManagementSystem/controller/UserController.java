package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.request.RegisterUserRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.RegisterUserResponseDTO;
import com.ismail.LibraryManagementSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public RegisterUserResponseDTO register(
            @Valid @RequestBody RegisterUserRequestDTO dto) {

        return service.register(dto);
    }
}