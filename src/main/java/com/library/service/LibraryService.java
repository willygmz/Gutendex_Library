package com.library.service;

import com.library.domain.Book;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class LibraryService {
    private final List<Book> inventory = new ArrayList<>();
    private final Set<String> checkedOutBookIds = new HashSet<>();

    public void addBook(Book book) {
        inventory.add(book);
    }

    public void displayAllBooks() {
        if (inventory.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        System.out.println("\n--- All Library Books ---");
        inventory.stream()
                 .map(book -> book.displayFormat(checkedOutBookIds.contains(book.id())))
                 .forEach(System.out::println);
        System.out.println("-------------------------");
    }

    public void displayAvailableBooks() {
        List<Book> availableBooks = inventory.stream()
                .filter(book -> !checkedOutBookIds.contains(book.id()))
                .collect(Collectors.toList());

        System.out.println("\n--- Available Books ---");
        if (availableBooks.isEmpty()) {
            System.out.println("No books are currently available.");
        } else {
            availableBooks.forEach(book -> System.out.println(book.displayFormat(false)));
        }
        System.out.println("-----------------------");
    }

    public void checkoutBook(String id) {
        inventory.stream()
            .filter(book -> book.id().equalsIgnoreCase(id))
            .findFirst()
            .ifPresentOrElse(
                book -> {
                    if (checkedOutBookIds.add(book.id())) {
                        System.out.println("Success: You checked out '" + book.title() + "'.");
                    } else {
                        System.out.println("Error: That book is already checked out.");
                    }
                },
                () -> System.out.println("Error: Book with ID '" + id + "' not found.")
            );
    }

    public void returnBook(String id) {
        inventory.stream()
            .filter(book -> book.id().equals(id))
            .findFirst()
            .ifPresentOrElse(
                book -> {
                    if (checkedOutBookIds.remove(book.id())) {
                        System.out.println("Success: You returned '" + book.title() + "'.");
                    } else {
                        System.out.println("Error: This book was not checked out.");
                    }
                },
                () -> System.out.println("Error: Book with ID '" + id + "' not found.")
            );
    }
    
    public void clearInventory() {
        inventory.clear();
        checkedOutBookIds.clear();
    }
}
