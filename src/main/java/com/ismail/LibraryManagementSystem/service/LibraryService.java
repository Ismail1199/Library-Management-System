package com.ismail.LibraryManagementSystem.service;

import com.ismail.LibraryManagementSystem.dto.request.CreateLibraryRequestDTO;
import com.ismail.LibraryManagementSystem.dto.response.CreateLibraryResponseDTO;
import com.ismail.LibraryManagementSystem.entity.Library;
import com.ismail.LibraryManagementSystem.exception.DuplicateLibraryException;
import com.ismail.LibraryManagementSystem.repository.LibraryRepository;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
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

}