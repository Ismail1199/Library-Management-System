package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class BookDetailsResponseDTO {

    private Long id;

    private String title;

    private String author;

    private String genre;

    private String isbn;

    private Integer publicationYear;

    private String description;

    private List<BookLibraryDTO> libraries;

}