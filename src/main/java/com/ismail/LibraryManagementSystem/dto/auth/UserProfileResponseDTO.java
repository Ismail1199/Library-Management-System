package com.ismail.LibraryManagementSystem.dto.auth;

import com.ismail.LibraryManagementSystem.enums.Role;
import lombok.Data;

@Data
public class UserProfileResponseDTO {

    private Long id;

    private String name;

    private String email;

    private Role role;

}