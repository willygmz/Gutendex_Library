package com.library;

import com.library.domain.Book;
import com.library.service.GutendexService;
import com.library.service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService myLibrary = new LibraryService();
        GutendexService apiService = new GutendexService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\nWelcome to the Java Library with Live API Integration!");

        while (running) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Search API & Load Books");
            System.out.println("2. View ALL loaded books");
            System.out.println("3. View ONLY AVAILABLE books");
            System.out.println("4. Checkout a book");
            System.out.println("5. Return a book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter a topic or author to search (e.g., 'Frankenstein', 'Dickens', 'Space'): ");
                    String topic = scanner.nextLine().trim();
                    List<Book> newBooks = apiService.searchBooks(topic);
                    
                    if (newBooks.isEmpty()) {
                        System.out.println("No books found for that topic.");
                    } else {
                        myLibrary.clearInventory();
                        newBooks.forEach(myLibrary::addBook);
                        System.out.println("Successfully loaded " + newBooks.size() + " books!");
                    }
                }
                case "2" -> myLibrary.displayAllBooks();
                case "3" -> myLibrary.displayAvailableBooks();
                case "4" -> {
                    System.out.print("Enter the ID of the book to checkout (e.g., G-84): ");
                    myLibrary.checkoutBook(scanner.nextLine().trim());
                }
                case "5" -> {
                    System.out.print("Enter the ID of the book to return: ");
                    myLibrary.returnBook(scanner.nextLine().trim());
                }
                case "6" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
