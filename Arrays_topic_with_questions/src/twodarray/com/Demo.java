package twodarray.com;

public class Demo {

	public static void main(String[] args) {
		
		/// sum of the 2D array
		
//		int marks[][] = {
//				
//				{84,78, 98},
//				{94, 76, 65},
//				{54, 64, 57}
//                
//				
//		};
//		int sum = 0;
//		
//		for(int i = 0; i < marks.length; i++) {
//			for(int j = 0; j < marks.length; j++) {
//				sum = sum + marks[i][j] ;	
//			}
//		}
//		System.out.println(sum);
//				
		
		
//		int marks[][] = {
//				{84,78, 98},
//				{94, 76, 65},
//				{54, 64, 57},
//				{58, 97,63}
//		};
//		
//		for(int i = 0; i < marks.length; i++) {
//			for(int j = 0; j < marks[i].length; j++) {
//			System.out.print(marks[i][j] + " ");
//			}
//			System.out.println();
//		}
		
		
//// 4. Write a Java program to print all array elements using a while loop.
//		
//		int marks[][] = {
//				{84,78, 98},
//				{94, 76, 65},
//				{54, 64, 57},
//				{58, 97,63}
//		};
//		int i = 0;
//	
//		while(i < marks.length) {
//			int j = 0;
//			while(j < marks[i].length) {
//				System.out.print(marks[i][j] + " ");
//				j++;
//			}
//			System.out.println();
//			i++;
//		}
		
		
/// 5.Write a Java program to find the number of rows in a 2D array.

//		int marks[][] = {
//				{84,78, 98},
//				{94, 76, 65},
//				{54, 64, 57},
//				{58, 97,63}
//		};
//		
//		System.out.println("2D array length : "+ marks.length);
		

/// 6. Write a Java program to find the number of columns in a 2D array.

		
//		int marks[][] = {
//		  {84,78, 98},
//		  {94, 76, 65},
//	      {54, 64, 57},
//	      {58, 97,63}
//     };
//		
//		int count = 0; 
//		for(int i = 0; i < marks.length; i++ ) {
//			for(int j = 0; j < marks[i].length; j++) {
//				count++;
//			}
//		}
//		System.out.println(count);
		
		
//// 7. Write a Java program to find the largest element in a 2D array.

		
//		int marks[][] = {
//		    {84,78, 98},
//		    {94, 76, 65},
//	        {54, 64, 57},
//	        {58, 97,63}
//      };
//		
//		int largest = marks[0][0];
//		
//		for(int i = 0 ; i < marks.length; i++) {
//			for(int j = 0; j < marks[i].length; j++) {
//				
//				if(largest < marks[i][j] ) {
//					largest = marks[i][j];
//				}
//			}
//		}
//		
//		System.out.println(largest);

		
		
//// 8. Write a Java program to find the smallest element in a 2D array.

	
//		int marks[][] = {
//	    {84,78, 98},
//	    {94, 76, 65},
//        {54, 64, 57},
//        {58, 97,63}
//  };
//	
//	int smallest = marks[0][0];
//	
//	for(int i = 0 ; i < marks.length; i++) {
//		for(int j = 0; j < marks[i].length; j++) {
//			
//			if(smallest > marks[i][j] ) {
//				smallest = marks[i][j];
//			}
//		}
//	}
//	
//	System.out.println(smallest);
		
		
//// 9. Write a Java program to count even numbers in a 2D array.

//		int marks[][] = {
//	    {84,78, 98},
//	    {94, 76, 65},
//      {54, 64, 57},
//      {58, 97,63}
//    };
//		
//		int count = 0;
//		for(int i = 0; i < marks.length; i++) {
//			for(int j = 0; j < marks[i].length; j++) {
//				
//				if(marks[i][j] % 2 == 0) {
//					count++;
//				}
//			}
//		}
//		System.out.println("even number :" + count);
		
		
		
//// 10 . Write a Java program to count odd numbers in a 2D array.

//		int marks[][] = {
//	    {84,78, 98},
//	    {94, 76, 65},
//        {54, 64, 57},
//        {58, 97,63}
//     };
//		
//		int count = 0;
//		for(int i = 0; i < marks.length; i++) {
//			for(int j = 0; j < marks[i].length; j++) {
//				
//				if(marks[i][j] % 2 != 0) {
//					count++;
//				}
//			}
//		}
//		System.out.println("odd number :" + count);
		

/// 11. Write a Java program to calculate the sum of even and odd elements separately.
		
//		int marks[][] = {
//	      {84,78, 98},
//	      {94, 76, 65},
//          {54, 64, 57},
//          {58, 97,63}
//		};
//		
//		int evenNumber = 0;
//		int oddNumber = 0;
//		
//		for(int i = 0; i < marks.length; i++ ) {
//			for(int j = 0; j < marks[i].length; j++) {
//				
//				if(marks[i][j] % 2 == 0) {
//					evenNumber = evenNumber + marks[i][j];
//				} else {
//					oddNumber = oddNumber + marks[i][j];
//				}
//			}
//		}
//		System.out.println("sum of even number :" + evenNumber);
//		System.out.println("sum of odd number :" + oddNumber);
		
		
//// 12. Write a Java program to count positive numbers in a 2D array.

//		int number[][] = {
//	        {84,78, -98},
//	        {-94, -76, 65},
//          {54, -64, 57},
//          {58, 97,-63}
//		};
//		
//		int count = 0; 
//		
//		for(int i = 0 ; i < number.length; i++) {
//			for(int j = 0 ; j < number[i].length; j++) {
//				
//				if(number[i][j] > 0) {
//					count++;
//				}
//			}
//		}
//		System.out.println("positive number : "+ count);
		
		

/// 13. Write a Java program to count negative numbers in a 2D array.

//		int number[][] = {
//	      {84,78, -98},
//	      {-94, -76, 65},
//          {54, -64, 57},
//          {58, 97,-63}
//		};
//		
//		int count = 0;
//		for(int i = 0 ; i < number.length; i++) {
//		for(int j = 0 ; j < number[i].length; j++) {
//			
//			if(number[i][j] < 0) {
//				count++;
//			}
//		}
//	}
//	System.out.println("negative number : " + count);
		
	
		
//// 14. Write a Java program to search a given element in a 2D array.

//		int numbers[][] = {
//	      {84,78, -98},
//	      {-94, -76, 65},
//          {54, -64, 57},
//          {58, 97,-63}
//		};
//		
//		
//		int search = 78;
//		boolean found = false;
//		for(int i = 0 ; i < numbers.length; i++) {
//			for(int j = 0; j < numbers[i].length; j++) {
//				
//				if(search == numbers[i][j]) {
//					System.out.println("found the number :" + search);
//					found = true;
//					break;
//					
//				}
//			}
//		
//		   if (found) {
//		        break;
//		    }
//	}
//		
//		if(found == false) {
//			System.out.println("not found");
//		};
	
		
		
//// 15 . average
//		int marks[][] = {
//				         
//				{45, 43, 64},
//				{34, 55, 46},
//				{54, 76}
//		};
//		int sum = 0;
//
//
//		
//		for(int i = 0; i < marks.length; i++) {
//	    for(int j = 0; j < marks[i].length; j++) {
//	    sum = sum + marks[i][j];
//	   }
//		}
//		double average = sum / marks.length; 
//		System.out.println(average);
//		

		

//// 16. Write a Java program to find the index (row and column) of a given element.
		
//		
//		int numbers[][] = {
//          {45, 43, 64},
//          {34, 55, 46},
//          {54, 76, 87},
//          {78, 73, 69}
//      };
//		
//		int search = 69;
//		boolean found = false;
//		
//		for(int i = 0; i < numbers.length; i++) {
//		    for(int j = 0; j < numbers[i].length; j++) {
//		    	
//		    	if(numbers[i][j] == search) {
//		    		System.out.println("found :");
//		    		System.out.println("row index :" + i);
//		    		System.out.println("column index :" + j);
//		    		found = true;
//		    		break;
//		    	}
//		    }
//		
//		
//		if(found) {
//			break;
//		}
//		}
//		
//		if(found == false) {
//			System.out.println("not found the element :");
//		}
		
		

		
	}
}
