package qpa.com;
import java.util.Scanner;
public class Age {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);	
		System.out.print("Enter your age : ");
		int age = sc.nextInt();
		
		try {
			if(age < 18) {
				throw new IllegalArgumentException(
					"Age must be 18 or above"
				);
			}
			System.out.println("Eligible");
			
		} catch(IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());

		}
		
		
	}
}
