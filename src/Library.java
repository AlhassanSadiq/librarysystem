import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<String, Book> booksByTitle = new LinkedHashMap<>();

    public String addBook(String title, String author, int quantity) {
        String normalizedTitle = normalizeTitle(title);
        validateAuthor(author);
        validateQuantity(quantity);

        Book existingBook = booksByTitle.get(normalizedTitle);
        if (existingBook != null) {
            existingBook.increaseQuantity(quantity);
            return "Book already exists. Quantity updated successfully.";
        }

        Book newBook = new Book(title, author, quantity);
        booksByTitle.put(normalizedTitle, newBook);
        return "Book added successfully.";
    }

    public String borrowBook(String title, int quantity) {
        validateQuantity(quantity);

        Book book = findBook(title);
        if (book == null) {
            return "Book not found. Please check the title and try again.";
        }

        if (!book.borrowCopies(quantity)) {
            return "Not enough copies available. Current stock: " + book.getAvailableQuantity() + ".";
        }

        return "Borrowed " + quantity + " copy/copies of \"" + book.getTitle() + "\" successfully.";
    }

    public String returnBook(String title, int quantity) {
        validateQuantity(quantity);

        Book book = findBook(title);
        if (book == null) {
            return "Cannot return book. It does not exist in the library catalog.";
        }

        book.returnCopies(quantity);
        return "Returned " + quantity + " copy/copies of \"" + book.getTitle() + "\" successfully.";
    }

    public Book findBook(String title) {
        return booksByTitle.get(normalizeTitle(title));
    }

    public List<Book> getAllBooks() {
        Collection<Book> books = booksByTitle.values();
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sortedBooks;
    }

    public boolean hasBooks() {
        return !booksByTitle.isEmpty();
    }

    private String normalizeTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        return title.trim().toLowerCase();
    }

    private void validateAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
    }
}
