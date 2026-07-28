package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.dto.auth.UserProfileResponseDTO;
import com.ismail.LibraryManagementSystem.dto.request.CreateLibrarianRequestDTO;
import com.ismail.LibraryManagementSystem.dto.request.RegisterUserRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.RegisterUserResponseDTO;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.entity.User;
import com.ismail.LibraryManagementSystem.enums.Role;
import com.ismail.LibraryManagementSystem.exception.DuplicateEmailException;
import com.ismail.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.ismail.LibraryManagementSystem.repository.LibraryRepository;
import com.ismail.LibraryManagementSystem.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final LibraryRepository libraryRepository;

    public UserService(UserRepository repository,
                       PasswordEncoder encoder,
                       LibraryRepository libraryRepository) {

        this.repository = repository;
        this.encoder = encoder;
        this.libraryRepository = libraryRepository;
    }

    public RegisterUserResponseDTO register(RegisterUserRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered");
        }

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(Role.USER);

        repository.save(user);

        return mapToResponse(user);
    }

    public RegisterUserResponseDTO createLibrarian(CreateLibrarianRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered");
        }

        Library library = libraryRepository.findById(dto.getLibraryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Library not found"));

        User librarian = new User();

        librarian.setName(dto.getName());
        librarian.setEmail(dto.getEmail());
        librarian.setPassword(encoder.encode(dto.getPassword()));
        librarian.setRole(Role.LIBRARIAN);
        librarian.setLibrary(library);

        repository.save(librarian);

        return mapToResponse(librarian);
    }

    private RegisterUserResponseDTO mapToResponse(User user) {

        RegisterUserResponseDTO response = new RegisterUserResponseDTO();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }

    public UserProfileResponseDTO getCurrentUser(String email){

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        UserProfileResponseDTO dto =
                new UserProfileResponseDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }
}