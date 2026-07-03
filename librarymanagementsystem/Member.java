package librarymanagementsystem;

public class Member extends Person {

    private int membershipId;
    private int booksIssued;

    static int totalMembers = 0;

    public Member() {
        super();
        totalMembers++;
    }

    public void setMembershipId(int membershipId) {
        this.membershipId = membershipId;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public void issueBook() {
        booksIssued++;
    }

    public void returnBook() {
        if (booksIssued > 0)
            booksIssued--;
    }

    public void displayMemberDetails() {
        displayPersonDetails();
        System.out.println("Membership ID : " + membershipId);
        System.out.println("Books Issued : " + booksIssued);
    }

    @Override
    public void displayPersonDetails() {
        super.displayPersonDetails();
    }
}