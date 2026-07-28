package com.ismail.LibraryManagementSystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBookRequestDTO {

    @NotBlank(message = "Title cannot be empty")
    private String title;

    @NotBlank(message = "Author cannot be empty")
    private String author;

    @NotBlank(message = "Genre cannot be empty")
    private String genre;

    private String description;

    @NotBlank(message = "ISBN cannot be empty")
    private String isbn;

    @NotNull(message = "Publication year is required")
    private Integer publicationYear;
}