package question.com;

public class Question_practice_one {

	public static void main(String[] args) {

/// 1. Write a Java program to declare an integer array and print all
///    its elements.

//		int[] arrays = {10, 20, 30, 40, 50};
//		for (int num : arrays) {
//			System.out.println(num);
//		}
		
		
/// 2. Write a Java program to print all array elements using a while loop.

//		int[] arr = {10, 20, 30, 40, 50, 60, 70,80};
//		int i = 0;
//		while(i < arr.length ) {
//			System.out.println(arr[i]);
//			i++;
//		}

/// 3. Write a program to take 5 integers from the user using Scanner and store
/// them in an array.

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter your numbers :");
//		int[] numbers = new int[5];
//		
//		for(int i = 0; i < numbers.length; i++) {
//			numbers[i] = sc.nextInt();
//		}
//		
//		System.out.println("you are numbers :");
//		
//		for (int num: numbers) {
//			System.out.println(num);
//		}

/// 4. Find the sum of all elements in an array.

//		int[] marks = { 65, 57, 74, 84, 54, 80};
//		int sum = 0;
//		
//		for(int i = marks.length; i >= 0; i++) {
//			sum = sum + marks[i];
//		}
//		System.out.println(sum);
		
		
/// 5. Find the largest element in an array.
		
//		int[] numbers = {10, 20, 30, 40, 50, 60, 70};
//		int largest = numbers[0];
//		
//		for(int i = 0 ; i < numbers.length; i++) {
//			
//			if(numbers[i] > largest) {
//				largest = numbers[i];
//			}
//		}
//		System.out.println(largest);

		
/// 6.Write a program to find the length of an array.
//
//		int[] numbers = { 10,20,30,40,50};
//		System.out.println(numbers.length);	
		
/// 7. Write a program to calculate the average of array elements.

//		int[] num = {1, 2, 3, 4,5};
//		int sum = 0;
//		for(int i = 0; i < num.length; i++) {
//			sum = sum + num[i];
//		}
//
//		double average = sum / num.length;
//		System.out.println(average);
		

/// 8. Write a program to count even numbers in an array.

//		int[] num = {10, 15, 20, 25, 30, 35, 40 };
//		int count = 0;
//		
//		for(int i = 0; i < num.length; i++) {
//			if(num[i] % 2 == 0) {
//				count++;
//			}
//		}
//		System.out.println(count);
		
		
/// 9. Write a program to count odd numbers in an array.

//		int[] num = {10, 15, 20, 25, 30, 35, 40 };
//		int count = 0;
//		
//		for(int i = 0; i < num.length; i++) {
//			if(num[i] % 2 != 0) {
//				count++;
//			}
//		}
//		System.out.println(count);
		

/// 10. Write a program to print all even elements.

//		int[] num = {10, 15, 20, 25, 30, 35, 40};
//		for (int even : num) {
//			if(even % 2 == 0) {
//				System.out.println(even);
//			}
//		}
		
/// 11. Write a program to print all odd elements.

//		int[] OddNum = {10, 15, 20, 25, 30, 35, 40};
//		for (int odd : OddNum) {
//		    if(odd % 2 != 0) {
//		    	System.out.println(odd);
//		    }
//		}

		
//// 12. Write a program to find the positive numbers in an array.

//	int[] numbers = {10, -15, 20, -25, 30, -35, -40};
//	for (int num : numbers) {
//		if(num > 0) {
//			System.out.println("positive num : " + num);
//		}
//	}

		
/// 13. Write a program to find the negative numbers in an array.

//		int[] numbers = {10, -15, 20, -25, 30, -35, -40};
//		for (int num : numbers) {
//			if(num < 0) {
//				System.out.println("negative num : " + num);
//			}
//		}
		
		
/// 14. Write a program to count positive, negative and zero elements.

//		int[] numbers = {10, -15, 20, -25, 0, 30, -35, -40, 0, 12};
//		int positive = 0;
//		int negative = 0;
//		int zero = 0;
//		
//		for(int i = 0; i < numbers.length; i++) {
//			
//			if(numbers[i] > 0) {
//				positive++;
//			} else if(numbers[i] < 0 ) {
//				negative++;
//			} else {
//				zero++;
//			}
//		}
//		System.out.println("positive num :" + positive);
//		System.out.println("negative num :" + negative);
//		System.out.println("zero num :" + zero);
		
		
//// 15. Write a program to search for a given element in an array.

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter your number :");
//		
//		int[] arr = {1, 2,3 ,5,6,7,21,23,43};
//		int search = sc.nextInt();
//		
//		boolean found = false;
//		for(int i = 0; i < arr.length; i++) {
//			if(arr[i] == search) {
//				System.out.println("Element fount at index : " + i);
//				found = true;
//				break;
//			}
//			
//		}
//		
//		if(found == false) {
//			System.out.println("Element not found :");
//		}
		
		
/// 16. Write a program to find the index of a given element.

//		int[] arr = {10,20, 30, 40, 50, 60, 70};
//		
//		int search = 40;
//		int index = -1;
//		
//		for(int i = 0 ; i < arr.length; i++) {
//			if(arr[i] == search) {
//				index = i;
//				break;
//			}
//		}
//		
//		if(index != -1) {
//			System.out.println("Element found at index: " + index);
//		} else {
//			System.out.println("Element not found");
//		}
//		
//		
		
		
/// 17. Write a program to copy one array into another array.

//		int[] arr1 = { 10, 20, 30, 40, 50 };
//		int[] arr2 = new int[arr1.length];
//		
//		for(int i = 0 ; i < arr1.length; i++) {
//			arr2[i] = arr1[i];
//		}
//		System.out.println("original array");
//		
//        System.out.println("Original Array:");
//
//		for(int i = 0; i < arr1.length; i++) {
//			System.out.println(arr1[i] + " ");
//		}
//		
//        System.out.println("\nCopied Array:");
//        for (int i = 0; i < arr2.length; i++) {
//            System.out.print(arr2[i] + " ");
//        }
//		

		
/// 18. Write a program to calculate the sum of odd elements.

//		int[] arr = {10, 20, 30, 40, 50, 60 };
//		int count = 0;
//	
//		
//		for(int i = 0; i < arr.length; i++) {
//			if(arr[i] % 2 != 0) {
//			 count++;
//			}
//		} 
//		System.out.println(count);


/// 19. Write a Java program to print the array elements in reverse order.
//
//		int[] arr = {10, 20, 30, 40, 50, 60 };
//		for(int i = arr.length - 1; i >= 0 ; i--) {
//			System.out.println(arr[i]);
//		}

		
		


		
		
		
	}
}
