package com.ismail.LibraryManagementSystem.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddBookToLibraryRequestDTO {

    @Min(value = 1, message = "Copies must be at least 1")
    private Integer availableCopies;

    @NotBlank(message = "Rack number is required")
    private String rackNumber;

    private Boolean available;
}