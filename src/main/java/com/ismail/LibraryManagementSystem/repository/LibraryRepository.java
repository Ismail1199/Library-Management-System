package com.ismail.LibraryManagementSystem.repository;

import com.ismail.LibraryManagementSystem.entity.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LibraryRepository extends JpaRepository<Library, Long> {

    Optional<Library> findByName(String name);

}