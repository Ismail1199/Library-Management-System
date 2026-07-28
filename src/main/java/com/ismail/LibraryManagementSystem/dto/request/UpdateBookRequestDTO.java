package com.ismail.LibraryManagementSystem.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateBookRequestDTO {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    private String genre;

    private String description;

    @NotBlank
    private String isbn;

    @Min(1000)
    private Integer publicationYear;

}