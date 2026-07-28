package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class LibraryBookDTO {

    private Long bookId;

    private String title;

    private String author;

    private String genre;

    private String isbn;

    private String rackNumber;

    private Integer availableCopies;

    private Boolean available;

}