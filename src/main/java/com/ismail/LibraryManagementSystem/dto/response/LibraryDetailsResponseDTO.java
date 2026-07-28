package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class LibraryDetailsResponseDTO {

    private Long id;

    private String name;

    private String address;

    private String phone;

    private List<LibraryBookDTO> books;

}