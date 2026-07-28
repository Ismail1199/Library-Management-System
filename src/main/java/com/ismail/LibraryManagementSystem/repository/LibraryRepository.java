package com.ismail.LibraryManagementSystem.repository;

import com.ismail.LibraryManagementSystem.entity.Library;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<Library, Long> {

}