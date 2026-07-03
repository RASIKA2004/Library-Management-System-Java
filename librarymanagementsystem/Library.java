package librarymanagementsystem;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Manages books, members and transactions
public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully");
    }

    public Book searchBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member Added Successfully");
    }

    public Member searchMember(int membershipId) {
        for (Member m : members) {
            if (m.getMembershipId() == membershipId) {
                return m;
            }
        }
        return null;
    }

    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No Members Found");
            return;
        }

        for (Member m : members) {
            m.displayMemberDetails();
        }
    }

    public void issueBook(int bookId)
            throws BookNotAvailableException {

        Book b = searchBook(bookId);

        if (b == null) {
            System.out.println("Book Not Found");
            return;
        }

        if (b.isIssued()) {
            throw new BookNotAvailableException(
                    "Book Already Issued");
        }

        b.issueBook();
        System.out.println("Book Issued Successfully");
    }

    public void returnBook(int bookId) {

        Book b = searchBook(bookId);

        if (b == null) {
            System.out.println("Book Not Found");
            return;
        }

        b.returnBook();
        System.out.println("Book Returned Successfully");
    }

    public void saveBooksToFile() {

        try {
            FileWriter fw = new FileWriter("books.txt");

            for (Book b : books) {
                fw.write(b.toString() + "\n");
            }

            fw.close();

            System.out.println("Books Saved Successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}