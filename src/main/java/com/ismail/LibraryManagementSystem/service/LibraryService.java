package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.dto.request.CreateLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateLibraryResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.LibraryBookDTO;
import com.ismail.LibraryManagementSystem.dto.response.LibraryDetailsResponseDTO;
import com.ismail.LibraryManagementSystem.dto.response.LibraryInventoryResponseDTO;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.entity.LibraryBook;
import com.ismail.LibraryManagementSystem.exception.DuplicateLibraryException;
import com.ismail.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.ismail.LibraryManagementSystem.repository.LibraryBookRepository;
import com.ismail.LibraryManagementSystem.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository repository;
    private final LibraryBookRepository libraryBookRepository;

    public LibraryService(
            LibraryRepository repository,
            LibraryBookRepository libraryBookRepository) {

        this.repository = repository;
        this.libraryBookRepository = libraryBookRepository;
    }
    public CreateLibraryResponseDTO createLibrary(CreateLibraryRequestDTO dto){

        if(repository.findByName(dto.getName()).isPresent()){
            throw new DuplicateLibraryException("Library already exists.");
        }

        Library library = new Library();

        library.setName(dto.getName());
        library.setAddress(dto.getAddress());
        library.setPhone(dto.getPhone());

        repository.save(library);

        CreateLibraryResponseDTO response =
                new CreateLibraryResponseDTO();

        response.setId(library.getId());
        response.setName(library.getName());
        response.setAddress(library.getAddress());
        response.setPhone(library.getPhone());

        return response;
    }

    public List<Library> getAllLibraries() {
        return repository.findAll();
    }

    public LibraryDetailsResponseDTO getLibraryById(Long id) {

        Library library = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Library not found"));

        LibraryDetailsResponseDTO response =
                new LibraryDetailsResponseDTO();

        response.setId(library.getId());
        response.setName(library.getName());
        response.setAddress(library.getAddress());
        response.setPhone(library.getPhone());

        List<LibraryBook> libraryBooks =
                libraryBookRepository.findByLibrary(library);

        List<LibraryBookDTO> books = libraryBooks.stream()
                .map(lb -> {

                    LibraryBookDTO dto = new LibraryBookDTO();

                    dto.setBookId(lb.getBook().getId());
                    dto.setTitle(lb.getBook().getTitle());
                    dto.setAuthor(lb.getBook().getAuthor());
                    dto.setGenre(lb.getBook().getGenre());
                    dto.setIsbn(lb.getBook().getIsbn());

                    dto.setRackNumber(lb.getRackNumber());
                    dto.setAvailableCopies(lb.getAvailableCopies());
                    dto.setAvailable(lb.getAvailable());

                    return dto;

                })
                .toList();

        response.setBooks(books);

        return response;

    }

    public List<LibraryInventoryResponseDTO> getBooksInLibrary(Long id) {

        Library library = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Library not found"));

        List<LibraryBook> inventory =
                libraryBookRepository.findByLibrary(library);

        List<LibraryInventoryResponseDTO> response =
                new ArrayList<>();

        for (LibraryBook lb : inventory) {

            LibraryInventoryResponseDTO dto =
                    new LibraryInventoryResponseDTO();

            dto.setBookId(lb.getBook().getId());
            dto.setTitle(lb.getBook().getTitle());
            dto.setAuthor(lb.getBook().getAuthor());
            dto.setGenre(lb.getBook().getGenre());
            dto.setAvailableCopies(lb.getAvailableCopies());
            dto.setRackNumber(lb.getRackNumber());
            dto.setAvailable(lb.getAvailable());

            response.add(dto);
        }

        return response;

    }
}