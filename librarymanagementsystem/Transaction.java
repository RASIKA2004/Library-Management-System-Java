package librarymanagementsystem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Handles issue return and fine calculation
public class Transaction {

    private int transactionId;
    private String issueDate;
    private String returnDate;
    private double fineAmount;

    public Transaction(int transactionId,
                       String issueDate,
                       String returnDate) {

        this.transactionId = transactionId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;

        calculateFine();
    }

    public void calculateFine() {

        LocalDate issue = LocalDate.parse(issueDate);
        LocalDate returned = LocalDate.parse(returnDate);

        long days =
                ChronoUnit.DAYS.between(issue, returned);

        if (days > 7) {
            fineAmount = (days - 7) * 10;
        } else {
            fineAmount = 0;
        }
    }

    public void displayTransaction() {

        System.out.println("\nTransaction Details");
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Issue Date : " + issueDate);
        System.out.println("Return Date : " + returnDate);
        System.out.println("Fine Amount : ₹" + fineAmount);
    }
}