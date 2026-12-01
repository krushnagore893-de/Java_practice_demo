package qpa.com;

public class Q2 {

	public static void main(String[] args) {
		
		/// 2. Write a program to handle an exception in a nested try-catch block.
		
	  try {
		  System.out.println("Outer try started :");
		  
		  try {
			  int result = 10 / 0;
			  System.out.println(result);
			
		} catch (ArithmeticException e) {
			System.out.println("Inner catch : Division by zero");
		}
		  
		  int[] arr = {10, 20};
		  System.out.println(arr[5]);
	} catch (Exception e) {
		
		System.out.println("Outer catch: Invalid array index");

	}
	  System.out.println("Program complete");
	}
}
