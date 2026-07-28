package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.dto.request.AddBookToLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.entity.Book;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.entity.LibraryBook;
import com.ismail.LibraryManagementSystem.exception.DuplicateLibraryBookException;
import com.ismail.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.ismail.LibraryManagementSystem.repository.BookRepository;
import com.ismail.LibraryManagementSystem.repository.LibraryBookRepository;
import com.ismail.LibraryManagementSystem.repository.LibraryRepository;
import org.springframework.stereotype.Service;

@Service
public class LibraryBookService {

    private final LibraryRepository libraryRepository;
    private final BookRepository bookRepository;
    private final LibraryBookRepository libraryBookRepository;

    public LibraryBookService(
            LibraryRepository libraryRepository,
            BookRepository bookRepository,
            LibraryBookRepository libraryBookRepository) {

        this.libraryRepository = libraryRepository;
        this.bookRepository = bookRepository;
        this.libraryBookRepository = libraryBookRepository;
    }

    public String addBookToLibrary(
            Long libraryId,
            Long bookId,
            AddBookToLibraryRequestDTO dto) {

        Library library =
                libraryRepository.findById(libraryId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Library not found"));

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Book not found"));

        if(libraryBookRepository
                .findByLibraryAndBook(library,book)
                .isPresent()) {

            throw new DuplicateLibraryBookException(
                    "Book already exists in this library");
        }

        LibraryBook libraryBook = new LibraryBook();

        libraryBook.setLibrary(library);
        libraryBook.setBook(book);
        libraryBook.setAvailableCopies(dto.getAvailableCopies());
        libraryBook.setRackNumber(dto.getRackNumber());
        libraryBook.setAvailableCopies(dto.getAvailableCopies());
        libraryBook.setRackNumber(dto.getRackNumber());
        libraryBook.setAvailable(dto.getAvailable());

        libraryBookRepository.save(libraryBook);

        return "Book added successfully.";

    }

}