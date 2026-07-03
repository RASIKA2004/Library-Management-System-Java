package librarymanagementsystem;
import java.util.Scanner;

public class Person {
    protected int personId;
    protected String name;
    protected String email;
    protected String mobileNumber;


    public Person() {}

        public void acceptPersonDetails() {

            Scanner sc = new Scanner (System.in);
            System.out.print("Enter Person ID: ");
            personId = sc.nextInt();
            sc.nextLine(); // Consume the newline character

            System.out.print("Enter Name: ");
            name = sc.nextLine();

            System.out.print("Enter Email: ");
            email = sc.nextLine();

            System.out.print("Enter Mobile Number: ");
            mobileNumber = sc.nextLine();
        }

        public void displayPersonDetails(){
            System.out.println("Person ID: " + personId);
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Mobile Number: " + mobileNumber);
        }

    }

    

