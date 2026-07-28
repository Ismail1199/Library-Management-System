package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class SearchBookResponseDTO {

    private Long id;
    private String title;
    private String author;
    private String genre;
    private String description;
    private String isbn;
    private Integer publicationYear;
    private List<LibraryAvailabilityDTO> libraries;

}