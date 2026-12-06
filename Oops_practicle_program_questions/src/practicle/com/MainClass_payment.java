package practicle.com;
import java.util.Scanner;
public class MainClass_payment {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== PAYMENT SYSTEM =====");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();

        Payment p;

        switch (choice) {

        case 1:
            p = new UPIPayment();
            p.makePayment(amount);
            break;

        case 2:
            p = new CardPayment();
            p.makePayment(amount);
            break;

        case 3:
            p = new NetBankingPayment();
            p.makePayment(amount);
            break;

        default:
            System.out.println("Invalid Payment Method!");
        }

        sc.close();
    }
}

