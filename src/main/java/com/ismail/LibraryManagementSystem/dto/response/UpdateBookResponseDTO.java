package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class UpdateBookResponseDTO {

    private Long id;

    private String title;

    private String author;

    private String genre;

    private String description;

    private String isbn;

    private Integer publicationYear;

}