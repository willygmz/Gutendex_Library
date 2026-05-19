# Library System with Live API Integration

A structured Java application that allows users to search for books via the Gutendex API, manage a local library inventory, and handle book checkouts/returns.

This project was migrated from a single-file script into a clean, layered architecture using Maven and Java 17+ best practices.

## Features

- **API Integration**: Search for books by topic or author using the [Gutendex API](https://gutendex.com/).
- **Inventory Management**: Maintain a list of books loaded from the API.
- **Checkout System**: Track which books are currently checked out or available.
- **Robust Parsing**: Uses Jackson for reliable JSON processing of API responses.
- **Layered Architecture**: Separates domain models, business logic (services), and the user interface.

## Project Structure

The project follows the standard Maven directory structure:

```text
library-system/
├── pom.xml                        # Maven configuration and dependencies
└── src/
    └── main/
        └── java/
            └── com/
                └── library/
                    ├── Main.java          # Entry point and User Interface loop
                    ├── domain/
                    │   └── Book.java      # Domain model (Java Record)
                    └── service/
                        ├── LibraryService.java   # Business logic for inventory/checkout
                        └── GutendexService.java  # API communication logic
```

## Technologies Used

- **Java 17**: Leverages modern features like Records and the improved `HttpClient`.
- **Maven**: Dependency management and build automation.
- **Jackson (Databind)**: High-performance JSON parsing for API responses.
- **Standard HttpClient**: Asynchronous/Synchronous HTTP communication.

## Getting Started

### Prerequisites

- Java 17 or higher.
- (Optional) Maven installed on your system.

### Running with an IDE

The easiest way to run the project is to open the `library-system` folder in an IDE like **IntelliJ IDEA**, **Eclipse**, or **VS Code**. The IDE will automatically detect the `pom.xml`, download the necessary dependencies, and allow you to run `Main.java` directly.

### Running with Maven (Command Line)

If you have Maven installed, you can build and run the project using the following commands in the `library-system` directory:

1. **Compile**:
   ```bash
   mvn clean compile
   ```

2. **Run**:
   ```bash
   mvn exec:java
   ```

## Best Practices Implemented

- **Dependency Injection**: Services are instantiated and can be injected, making the code more testable.
- **Separation of Concerns**: UI logic is kept in `Main.java`, while business and API logic are encapsulated in their respective service classes.
- **Immutability**: Uses Java Records for the `Book` model to ensure data integrity.
- **Error Handling**: Implements basic try-catch blocks and status code verification for API calls.



Here is a breakdown of the project's modules and the advanced Java concepts you demonstrated.

### 1. The Modules (Architecture)
The application is divided into 4 distinct components. This shows you understand **Separation of Concerns** (keeping different parts of a program responsible for different things).

*   **`Book` (The Data Model)**: This represents the data. Its only job is to hold the ID, title, and author of a book. It doesn't know anything about how a library works or how to fetch data from the internet.
*   **`Library` (The Business Logic / State Manager)**: This module manages the state of the application. It holds the lists of books and handles the rules (e.g., checking if a book exists before allowing it to be returned, ensuring a book can't be checked out twice).
*   **`GutendexService` (The External Integration)**: This module acts as a bridge to the outside world. Its only job is to talk to the Gutendex API, handle any network errors, parse the messy text that comes back, and turn it into clean `Book` objects that the rest of the application can understand.
*   **`Main` (The User Interface)**: This is the entry point. It manages the `Scanner` to read user input, prints menus to the console, and calls the appropriate methods in `Library` or `GutendexService` based on what the user chooses.

---

### 2. Key Concepts Covered (What to highlight in an interview)

If an interviewer asks about your code, these are the key technical concepts you successfully implemented:

#### A. Modern Data Structures (`record`)
Instead of writing a standard Java Class with 50 lines of boilerplate code (constructors, getters, setters, `hashCode`, `equals`), you used a Java 14+ `record`.
*   **What it proves:** You know how to write concise, modern Java. It also shows you understand **Immutability** (the idea that a data object shouldn't be altered after it's created, making the code safer and less prone to bugs).

#### B. Functional Programming (`Streams` and `Lambdas`)
Whenever you searched or filtered books (like in `displayAvailableBooks`), you used `inventory.stream().filter(...)` instead of traditional `for` loops.
*   **What it proves:** You understand declarative programming (telling the computer *what* to do, rather than exactly *how* to loop through it). Streams are heavily used in enterprise Java development.

#### C. Null Safety (`Optional<T>`)
In the `checkoutBook` method, searching for a book returns an `Optional<Book>`. You used `ifPresentOrElse()` to handle the result.
*   **What it proves:** `NullPointerException` is the most common error in Java. Using `Optional` proves you know the modern, safe way to handle situations where a search might return nothing.

#### D. Native Networking (`HttpClient`)
You used `java.net.http.HttpClient` to make HTTP GET requests and configured it to follow redirects automatically.
*   **What it proves:** You know how to consume RESTful APIs using standard Java libraries, without relying on massive external frameworks.

#### E. Manual Data Parsing (`Regex`)
Because OnlineGDB doesn't have JSON libraries, you used `Pattern` and `Matcher` with the `(?s)` flag to extract data across multiple lines.
*   **What it proves:** This shows excellent problem-solving skills. You proved that when you don't have the "perfect tool" (a JSON parser), you can still figure out how to extract the exact data you need using raw string manipulation and regular expressions.