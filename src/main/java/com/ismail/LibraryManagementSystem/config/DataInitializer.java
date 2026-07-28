package com.ismail.LibraryManagementSystem.config;

import com.ismail.LibraryManagementSystem.entity.*;
import com.ismail.LibraryManagementSystem.enums.Role;
import com.ismail.LibraryManagementSystem.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(
            UserRepository userRepository,
            LibraryRepository libraryRepository,
            BookRepository bookRepository,
            LibraryBookRepository libraryBookRepository,
            PasswordEncoder encoder) {

        return args -> {

            if (userRepository.count() > 0) {
                return;
            }

            // ---------- ADMIN ----------
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@library.com");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            // ---------- LIBRARIES ----------
            Library central = createLibrary("Central Library","Main Road, Kannur","9876543210");
            Library city = createLibrary("City Public Library","MG Road, Kannur","9999999999");
            Library knowledge = createLibrary("Knowledge Hub","Thalassery","9898989898");

            libraryRepository.save(central);
            libraryRepository.save(city);
            libraryRepository.save(knowledge);

            // ---------- LIBRARIANS ----------
            userRepository.save(createLibrarian("John","john@library.com","123456",central,encoder));
            userRepository.save(createLibrarian("Akhil","akhil@library.com","123456",city,encoder));
            userRepository.save(createLibrarian("Neha","neha@library.com","123456",knowledge,encoder));

            // ---------- BOOKS ----------
            Book cleanCode = createBook(
                    "Clean Code","Robert C. Martin","Programming",
                    "Software craftsmanship","9780132350884",2008);

            Book atomicHabits = createBook(
                    "Atomic Habits","James Clear","Self Help",
                    "Habit building","9781847941831",2018);

            Book alchemist = createBook(
                    "The Alchemist","Paulo Coelho","Fiction",
                    "A journey of self-discovery","9780061122415",1988);

            Book algorithms = createBook(
                    "Introduction to Algorithms","Thomas H. Cormen","Programming",
                    "Classic algorithms textbook","9780262046305",2009);

            Book richDad = createBook(
                    "Rich Dad Poor Dad","Robert Kiyosaki","Finance",
                    "Personal finance guide","9781612680194",1997);

            Book harryPotter = createBook(
                    "Harry Potter and the Philosopher's Stone","J. K. Rowling","Fantasy",
                    "First Harry Potter novel","9780747532699",1997);

            bookRepository.save(cleanCode);
            bookRepository.save(atomicHabits);
            bookRepository.save(alchemist);
            bookRepository.save(algorithms);
            bookRepository.save(richDad);
            bookRepository.save(harryPotter);

            // ---------- INVENTORY ----------
            libraryBookRepository.save(createInventory(central, cleanCode,5,"A12"));
            libraryBookRepository.save(createInventory(central, atomicHabits,4,"A15"));
            libraryBookRepository.save(createInventory(central, algorithms,6,"B02"));

            libraryBookRepository.save(createInventory(city, cleanCode,2,"C03"));
            libraryBookRepository.save(createInventory(city, harryPotter,8,"F01"));
            libraryBookRepository.save(createInventory(city, richDad,3,"D10"));

            libraryBookRepository.save(createInventory(knowledge, atomicHabits,7,"A01"));
            libraryBookRepository.save(createInventory(knowledge, alchemist,5,"A04"));
            libraryBookRepository.save(createInventory(knowledge, harryPotter,4,"E07"));
        };
    }

    private Library createLibrary(String name,String address,String phone){
        Library l=new Library();
        l.setName(name);
        l.setAddress(address);
        l.setPhone(phone);
        return l;
    }

    private User createLibrarian(String name,String email,String password,
                                 Library library,PasswordEncoder encoder){
        User u=new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(encoder.encode(password));
        u.setRole(Role.LIBRARIAN);
        u.setLibrary(library);
        return u;
    }

    private Book createBook(String title,String author,String genre,
                            String description,String isbn,Integer year){
        Book b=new Book();
        b.setTitle(title);
        b.setAuthor(author);
        b.setGenre(genre);
        b.setDescription(description);
        b.setIsbn(isbn);
        b.setPublicationYear(year);
        return b;
    }

    private LibraryBook createInventory(Library library,Book book,
                                        int copies,String rack){
        LibraryBook lb=new LibraryBook();
        lb.setLibrary(library);
        lb.setBook(book);
        lb.setAvailableCopies(copies);
        lb.setRackNumber(rack);
        lb.setAvailable(copies>0);
        return lb;
    }
}
