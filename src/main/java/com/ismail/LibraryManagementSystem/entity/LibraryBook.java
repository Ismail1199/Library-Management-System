package com.ismail.LibraryManagementSystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LibraryBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "library_id")
    private Library library;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private Integer availableCopies;

    private String rackNumber;

    private Boolean available;
}