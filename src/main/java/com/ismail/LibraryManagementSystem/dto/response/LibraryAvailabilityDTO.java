package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class LibraryAvailabilityDTO {

    private Long libraryId;
    private String libraryName;
    private String address;
    private Integer availableCopies;
    private String rackNumber;
    private Boolean available;

}