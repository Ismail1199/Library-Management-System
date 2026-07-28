package com.ismail.LibraryManagementSystem.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class DashboardResponseDTO {

    private Long totalBooks;

    private Long totalLibraries;

    private Long totalUsers;

    private List<SearchBookResponseDTO> recentBooks;

}