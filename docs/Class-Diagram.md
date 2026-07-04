# UML Class Diagram

```mermaid
classDiagram

class Person{
+int personId
+String name
+String email
+String mobile
+acceptPersonDetails()
+displayPersonDetails()
}

class Member{
-int membershipId
-int booksIssued
+addBook()
+returnBook()
+displayMember()
}

class Book{
-int bookId
-String title
-String author
-double price
-boolean isIssued
+issueBook()
+returnBook()
+displayBook()
}

class Library{
-ArrayList~Book~ books
-ArrayList~Member~ members
+addBook()
+addMember()
+issueBook()
+returnBook()
+displayBooks()
+displayMembers()
+saveBooksToFile()
}

class Transaction{
-int transactionId
-String issueDate
-String returnDate
+displayTransaction()
}

class BookNotAvailableException

class LibraryDemo{
+main()
}

Person <|-- Member
Library "1" --> "*" Book
Library "1" --> "*" Member
Transaction --> Book
Library ..> BookNotAvailableException
LibraryDemo --> Library
```