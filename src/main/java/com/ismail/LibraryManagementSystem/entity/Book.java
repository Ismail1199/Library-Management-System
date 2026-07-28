package com.ismail.LibraryManagementSystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    private String genre;

    @Column(length = 1000)
    private String description;

    @Column(unique = true)
    private String isbn;

    private Integer publicationYear;
}