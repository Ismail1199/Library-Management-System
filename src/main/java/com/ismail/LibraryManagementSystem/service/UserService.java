package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.enums.Role;
import com.ismail.LibraryManagementSystem.entity.User;
import com.ismail.LibraryManagementSystem.exception.DuplicateEmailException;
import com.ismail.LibraryManagementSystem.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.ismail.LibraryManagementSystem.dto.request.RegisterUserRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.RegisterUserResponseDTO;
import com.ismail.LibraryManagementSystem.enums.Role;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repository,
                       PasswordEncoder encoder) {

        this.repository = repository;
        this.encoder = encoder;
    }

    public RegisterUserResponseDTO register(RegisterUserRequestDTO dto) {

        if(repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered");
        }

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(Role.USER);

        repository.save(user);

        RegisterUserResponseDTO response = new RegisterUserResponseDTO();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());


        return response;
    }

}