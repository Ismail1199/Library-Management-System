package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

@Data
public class CreateLibraryResponseDTO {

    private Long id;

    private String name;

    private String address;

    private String phone;
}