package librarymanagementsystem;

public class Book  {

    private int bookId;
    private String title;
    private String author;
    private double price;
    private boolean isIssued;

    static int totalBooks=0;
    static String libraryName="MIT Central Library";

    public Book(int bookId, String title, String author, double price) {

        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be positive.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }



        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isIssued = false;
        totalBooks++;

    }
    public int getBookId() {
        return bookId;
    }
    public boolean isIssued() {
        return isIssued;
    }
     
    public String getTitle() {
        return title;
    }
    public void addBook(){
        System.out.println("Book Added Successfully!");

    }
    public void displayBook(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
        System.out.println("Is Issued: " + isIssued);
    }
    public void issueBook(){
        isIssued=true;
        System.out.println("Book issued successfully!");

    }
    public void returnBook(){
        isIssued=false;
        System.out.println("Book returned successfully!");

    }
    @Override
    public String toString(){
        return "Book ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Price: $" + price + ", Is Issued: " + isIssued;
    }
}
