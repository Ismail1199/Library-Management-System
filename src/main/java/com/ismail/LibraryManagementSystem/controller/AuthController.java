package com.ismail.LibraryManagementSystem.controller;

import com.ismail.LibraryManagementSystem.dto.auth.LoginRequestDTO;
import com.ismail.LibraryManagementSystem.dto.auth.LoginResponseDTO;
import com.ismail.LibraryManagementSystem.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dto){

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )

        );

        String token =
                jwtService.generateToken(dto.getEmail());

        return ResponseEntity.ok(

                new LoginResponseDTO(
                        token,
                        "Bearer"
                )

        );

    }
}