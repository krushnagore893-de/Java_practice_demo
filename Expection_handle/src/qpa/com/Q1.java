package qpa.com;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Q1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter first number :");
			int a = sc.nextInt();
			
			System.out.println("Enter second number :");
			int b = sc.nextInt();
			
			int result = a / b;
			System.out.println("Result: " + result);
			
		} catch(InputMismatchException e) {
			System.out.println("Please enter valid intergers.");
		} catch(ArithmeticException e) {
			System.out.println("Cannot divided by zero.");
		} finally {
			sc.close();
		}
		
	}
}
