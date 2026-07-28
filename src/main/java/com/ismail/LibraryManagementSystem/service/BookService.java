package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.dto.request.CreateBookRequestDTO;
import com.ismail.LibraryManagementSystem.dto.request.UpdateBookRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.*;
import com.ismail.LibraryManagementSystem.entity.Book;
import com.ismail.LibraryManagementSystem.entity.LibraryBook;
import com.ismail.LibraryManagementSystem.exception.DuplicateBookException;
import com.ismail.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.ismail.LibraryManagementSystem.repository.BookRepository;
import com.ismail.LibraryManagementSystem.repository.LibraryBookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;
    private final LibraryBookRepository libraryBookRepository;

    public BookService(BookRepository repository,
                       LibraryBookRepository libraryBookRepository) {

        this.repository = repository;
        this.libraryBookRepository = libraryBookRepository;

    }

    public CreateBookResponseDTO createBook(CreateBookRequestDTO dto) {

        if (repository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new DuplicateBookException("A book with this ISBN already exists.");
        }

        Book book = new Book();

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setDescription(dto.getDescription());
        book.setIsbn(dto.getIsbn());
        book.setPublicationYear(dto.getPublicationYear());

        repository.save(book);

        CreateBookResponseDTO response = new CreateBookResponseDTO();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setGenre(book.getGenre());
        response.setDescription(book.getDescription());
        response.setIsbn(book.getIsbn());
        response.setPublicationYear(book.getPublicationYear());

        return response;
    }

    public List<SearchBookResponseDTO> searchByTitle(String title) {

        List<Book> books =
                repository.findByTitleContainingIgnoreCase(title);

        return books.stream()
                .map(this::mapToSearchResponse)
                .toList();
    }

    public List<SearchBookResponseDTO> searchByAuthor(String author) {

        List<Book> books =
                repository.findByAuthorContainingIgnoreCase(author);

        return books.stream()
                .map(this::mapToSearchResponse)
                .toList();
    }

    public List<SearchBookResponseDTO> searchByGenre(String genre) {

        List<Book> books =
                repository.findByGenreContainingIgnoreCase(genre);

        return books.stream()
                .map(this::mapToSearchResponse)
                .toList();
    }

    private SearchBookResponseDTO mapToSearchResponse(Book book) {

        List<LibraryBook> libraryBooks =
                libraryBookRepository.findByBook(book);

        List<LibraryAvailabilityDTO> libraries =
                new ArrayList<>();

        for (LibraryBook lb : libraryBooks) {

            LibraryAvailabilityDTO dto =
                    new LibraryAvailabilityDTO();

            dto.setLibraryId(lb.getLibrary().getId());
            dto.setLibraryName(lb.getLibrary().getName());
            dto.setAddress(lb.getLibrary().getAddress());
            dto.setAvailableCopies(lb.getAvailableCopies());
            dto.setRackNumber(lb.getRackNumber());
            dto.setAvailable(lb.getAvailable());

            libraries.add(dto);
        }

        SearchBookResponseDTO response =
                new SearchBookResponseDTO();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setGenre(book.getGenre());
        response.setDescription(book.getDescription());
        response.setIsbn(book.getIsbn());
        response.setPublicationYear(book.getPublicationYear());
        response.setLibraries(libraries);

        return response;
    }

    public List<Book> getAllBooks(){

        return repository.findAll();

    }

    public BookDetailsResponseDTO getBookById(Long id) {

        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        BookDetailsResponseDTO response = new BookDetailsResponseDTO();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setGenre(book.getGenre());
        response.setIsbn(book.getIsbn());
        response.setPublicationYear(book.getPublicationYear());
        response.setDescription(book.getDescription());

        List<LibraryBook> libraryBooks =
                libraryBookRepository.findByBook(book);

        List<BookLibraryDTO> libraries = libraryBooks.stream()
                .map(lb -> {

                    BookLibraryDTO dto = new BookLibraryDTO();

                    dto.setLibraryId(lb.getLibrary().getId());
                    dto.setLibraryName(lb.getLibrary().getName());
                    dto.setAddress(lb.getLibrary().getAddress());

                    dto.setRackNumber(lb.getRackNumber());
                    dto.setAvailableCopies(lb.getAvailableCopies());
                    dto.setAvailable(lb.getAvailable());

                    return dto;

                })
                .toList();

        response.setLibraries(libraries);

        return response;

    }

    public UpdateBookResponseDTO updateBook(
            Long id,
            UpdateBookRequestDTO dto){

        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setDescription(dto.getDescription());
        book.setIsbn(dto.getIsbn());
        book.setPublicationYear(dto.getPublicationYear());

        repository.save(book);

        UpdateBookResponseDTO response =
                new UpdateBookResponseDTO();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setGenre(book.getGenre());
        response.setDescription(book.getDescription());
        response.setIsbn(book.getIsbn());
        response.setPublicationYear(book.getPublicationYear());

        return response;
    }

    public void deleteBook(Long id){

        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        if(libraryBookRepository.existsByBook(book)){
            throw new RuntimeException(
                    "Book exists in library inventory");
        }

        repository.delete(book);

    }
}