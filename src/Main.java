import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Library LIBRARY = new Library();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1:
                    handleAddBook();
                    break;
                case 2:
                    handleBorrowBook();
                    break;
                case 3:
                    handleReturnBook();
                    break;
                case 4:
                    handleDisplayBooks();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nThank you for using the Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 5.");
            }
        }

        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("\n====================================");
        System.out.println("      Library Management System");
        System.out.println("====================================");
        System.out.println("1. Add Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Display Available Books");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static int readMenuChoice() {
        while (true) {
            String input = SCANNER.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static void handleAddBook() {
        System.out.println("\nAdd a New Book");
        System.out.println("------------------------------------");

        String title = readNonEmptyText("Enter book title: ");
        String author = readNonEmptyText("Enter author name: ");
        int quantity = readPositiveInteger("Enter quantity: ");

        try {
            String message = LIBRARY.addBook(title, author, quantity);
            System.out.println(message);
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void handleBorrowBook() {
        System.out.println("\nBorrow a Book");
        System.out.println("------------------------------------");

        String title = readNonEmptyText("Enter book title: ");
        int quantity = readPositiveInteger("Enter quantity to borrow: ");

        try {
            String message = LIBRARY.borrowBook(title, quantity);
            System.out.println(message);
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void handleReturnBook() {
        System.out.println("\nReturn a Book");
        System.out.println("------------------------------------");

        String title = readNonEmptyText("Enter book title: ");
        int quantity = readPositiveInteger("Enter quantity to return: ");

        try {
            String message = LIBRARY.returnBook(title, quantity);
            System.out.println(message);
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void handleDisplayBooks() {
        System.out.println("\nAvailable Books");
        System.out.println("------------------------------------");

        if (!LIBRARY.hasBooks()) {
            System.out.println("No books are currently available in the library.");
            return;
        }

        List<Book> books = LIBRARY.getAllBooks();
        for (int index = 0; index < books.size(); index++) {
            Book book = books.get(index);
            System.out.printf(
                "%d. %s by %s | Available copies: %d%n",
                index + 1,
                book.getTitle(),
                book.getAuthor(),
                book.getAvailableQuantity()
            );
        }
    }

    private static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static int readPositiveInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.println("Please enter a number greater than zero.");
                    continue;
                }
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }
}
