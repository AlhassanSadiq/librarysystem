public class Book {
    private final String title;
    private final String author;
    private int availableQuantity;

    public Book(String title, String author, int availableQuantity) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }
        if (availableQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.title = title.trim();
        this.author = author.trim();
        this.availableQuantity = availableQuantity;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void increaseQuantity(int quantity) {
        validatePositiveQuantity(quantity);
        availableQuantity += quantity;
    }

    public boolean borrowCopies(int quantity) {
        validatePositiveQuantity(quantity);

        if (quantity > availableQuantity) {
            return false;
        }

        availableQuantity -= quantity;
        return true;
    }

    public void returnCopies(int quantity) {
        validatePositiveQuantity(quantity);
        availableQuantity += quantity;
    }

    private void validatePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
    }
}
