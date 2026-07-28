package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class LibraryInventoryResponseDTO {

    private Long bookId;

    private String title;

    private String author;

    private String genre;

    private Integer availableCopies;

    private String rackNumber;

    private Boolean available;

}