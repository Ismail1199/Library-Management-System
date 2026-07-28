package com.ismail.LibraryManagementSystem.repository;

import com.ismail.LibraryManagementSystem.entity.Book;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.entity.LibraryBook;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibraryBookRepository extends JpaRepository<LibraryBook, Long> {

    Optional<LibraryBook> findByLibraryAndBook(
            Library library,
            Book book
    );

    List<LibraryBook> findByBook(Book book);

    boolean existsByBook(Book book);

    List<LibraryBook> findByLibrary(Library library);

}