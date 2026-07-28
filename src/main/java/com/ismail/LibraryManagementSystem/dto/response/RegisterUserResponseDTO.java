package com.ismail.LibraryManagementSystem.dto.response;

import com.ismail.LibraryManagementSystem.enums.Role;
import lombok.Data;

@Data
public class RegisterUserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private Role role;
}