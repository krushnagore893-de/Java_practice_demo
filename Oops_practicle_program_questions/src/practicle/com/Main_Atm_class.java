package practicle.com;

import java.util.Scanner;

public class Main_Atm_class {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(1234, 10000);

        int attempts = 0;
       
        
        while (attempts < 3) {

            System.out.print("Enter ATM PIN: ");
            int pin = sc.nextInt();

            if (atm.checkPin(pin)) {
                System.out.println("PIN verified successfully.");
                
                break;
            }

            attempts++;
            System.out.println("Incorrect PIN.");

            if (attempts == 3) {
                System.out.println("ATM access blocked.");
            } else {
                System.out.println("Attempts remaining: " + (3 - attempts));
            }
        }
	}
}
