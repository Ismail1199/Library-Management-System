package com.ismail.LibraryManagementSystem.repository;

import com.ismail.LibraryManagementSystem.entity.LibraryBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryBookRepository extends JpaRepository<LibraryBook, Long> {

}