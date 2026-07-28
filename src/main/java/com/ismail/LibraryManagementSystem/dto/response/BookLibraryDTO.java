package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class BookLibraryDTO {

    private Long libraryId;

    private String libraryName;

    private String address;

    private String rackNumber;

    private Integer availableCopies;

    private Boolean available;

}