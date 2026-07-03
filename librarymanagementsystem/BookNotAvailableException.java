package librarymanagementsystem;

// Custom exception for unavailable books
public class BookNotAvailableException extends Exception {

    // Constructor
    public BookNotAvailableException(String message) {
        super(message);
    }
}