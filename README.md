# Library Management System

A clean Java console application for managing a small library catalog. The system allows users to add books, borrow available copies, return books, and view all books currently stored in the library.

## Features

- Add new books with title, author, and quantity
- Update quantity automatically when the same book is added again
- Borrow books with stock validation
- Return books safely
- Display all available books in a sorted list
- Case-insensitive book search for borrow and return operations
- Input validation with clear success and error messages
- Continuous menu loop until the user chooses to exit

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Console-based user interface

## Project Structure

```text
librarysytem/
├── README.md
└── src/
    ├── Book.java
    ├── Library.java
    └── Main.java
```

## How to Run the Project

1. Make sure Java is installed on your computer.
2. Open a terminal in the project folder.
3. Compile the source files:

```bash
javac src/*.java
```

4. Run the application:

```bash
java -cp src Main
```

## Example Usage

```text
====================================
      Library Management System
====================================
1. Add Book
2. Borrow Book
3. Return Book
4. Display Available Books
5. Exit
Choose an option: 1

Add a New Book
------------------------------------
Enter book title: Clean Code
Enter author name: Robert C. Martin
Enter quantity: 3
Book added successfully.
```

## Future Improvements

- Add persistent storage using a file or database
- Build a graphical user interface with JavaFX or Swing
- Expose the system through a REST API
- Add user authentication and librarian roles
- Track borrowing history and due dates

## Notes

This project is beginner-friendly, cleanly structured, and ready to upload to GitHub as a simple portfolio project or practice exercise.
