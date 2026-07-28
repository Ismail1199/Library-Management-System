package com.ismail.LibraryManagementSystem.exception;

public class DuplicateLibraryBookException
        extends RuntimeException {

    public DuplicateLibraryBookException(String message) {
        super(message);
    }

}