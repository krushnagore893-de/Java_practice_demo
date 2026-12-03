package practicle.com;
import java.util.Scanner;


public class MainClass_book {

public static void main(String[] args) {
	
	 Scanner sc = new Scanner(System.in);

     Book b = new Book(
             101,
             "Java",
             "James Gosling"
     );

     int choice;

     do {
         System.out.println("\n--- Library Menu ---");
         System.out.println("1. Issue Book");
         System.out.println("2. Return Book");
         System.out.println("3. Display Book Details");
         System.out.println("4. Exit");
         System.out.print("Enter your choice: ");

         choice = sc.nextInt();

         switch (choice) {

             case 1:
                 b.issueBook();
                 break;

             case 2:
                 b.returnBook();
                 break;

             case 3:
                 b.displayBookDetails();
                 break;

             case 4:
                 System.out.println("Exiting Library System.");
                 break;

             default:
                 System.out.println("Invalid choice.");
         }

     } while (choice != 4);

     sc.close();
}
}
