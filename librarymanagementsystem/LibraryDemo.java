package librarymanagementsystem;

import java.util.Scanner;

public class LibraryDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Add Member");
            System.out.println("4. Display Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Save Books To File");
            System.out.println("8. Fine Calculation Demo");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID : ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title : ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author : ");
                    String author = sc.nextLine();

                    System.out.print("Enter Price : ");
                    double price = sc.nextDouble();

                    Book book =
                            new Book(bookId,
                                    title,
                                    author,
                                    price);

                    library.addBook(book);
                    break;

                case 2:

                    library.displayBooks();
                    break;

                case 3:

                    Member member = new Member();

                    member.acceptPersonDetails();

                    System.out.print("Enter Membership ID : ");
                    int memberId = sc.nextInt();

                    member.setMembershipId(memberId);

                    library.addMember(member);
                    break;

                case 4:

                    library.displayMembers();
                    break;

                case 5:

                    try {

                        System.out.print("Enter Book ID : ");
                        int issueId = sc.nextInt();

                        library.issueBook(issueId);

                    } catch (BookNotAvailableException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 6:

                    System.out.print("Enter Book ID : ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                case 7:

                    library.saveBooksToFile();

                    break;

                case 8:

                    Transaction t =
                            new Transaction(
                                    1,
                                    "2025-06-01",
                                    "2025-06-15");

                    t.displayTransaction();

                    break;

                case 9:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}


//cd c:\Users\Admin\OneDrive\Documents\RPA\codes\java

//javac librarymanagementsystem\*.java

//java librarymanagementsystem.LibraryDemo