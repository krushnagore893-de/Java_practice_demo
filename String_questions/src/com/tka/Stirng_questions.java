package com.tka;

public class Stirng_questions {

	public static void main(String[] args) {
		
		//// 1. Write a Java program to count the number of consonants in a String.
		
//		String str = "Hello";
//		int count = 0;
//		
//		for(int i = 0 ; i < str.length(); i++) {
//			char ch = Character.toLowerCase(str.charAt(i));
//			
//			if(ch >= 'a' && ch <= 'z') {
//				if(ch != 'a' && ch != 'e' && ch != 'i'
//						&& ch != 'o' && ch != 'u') {
//					count++;
//				}
//			}
//		}
//		System.out.println(count);
//		

/// 2. Write a Java program to count the number of uppercase letters in a String.

//		String str = "JAva is ProgrAming";
//		int count = 0;
//		for(int i = 0; i < str.length(); i++) {
//			char ch = str.charAt(i);
//			
//			if(ch >= 'A' && ch <= 'Z') {
//				count++;
//			}
//		}
//		System.out.println(count);
		
	
		

		
/// 3 Write a Java program to count the number of lowercase letters in a String.
	
//		String str = "JAva is ProgrAming";
//		int count = 0;
//
//		for(int i = 0; i < str.length(); i++) {
//
//		    char ch = str.charAt(i);
//
//		    if(ch >= 'a' && ch <= 'z') {
//		        count++;
//		    }
//		}
//
//		System.out.println("Lowercase letters: " + count);

		
/// 4. Write a Java program to count the number of digits in a String.
		
//		String str = "Krushna123@gore123";
//		int count = 0;
//
//		for(int i = 0; i < str.length(); i++) {
//
//		    char ch = str.charAt(i);
//
//		    if(ch >= '0' && ch <= '9') {
//		        count++;
//		    }
//		}
//
//		System.out.println("Digits: " + count);
	
		
//// 5. Write a Java program to count the number of spaces in a String.
		

//		String str = "Java is a programming language";
//		int count = 0;
//
//		for(int i = 0; i < str.length(); i++) {
//
//		    char ch = str.charAt(i);
//
//		    if(ch == ' ') {
//		        count++;
//		    }
//		}
//
//		System.out.println("Spaces: " + count);
		
		
		
/// 6. Write a Java program to count the number of  special 
/// characters in a String.
//		
//		String str = "Java@123#Hello!";
//		int count = 0;
//
//		for(int i = 0; i < str.length(); i++) {
//
//		    char ch = str.charAt(i);
//
//		    if(!(ch >= 'A' && ch <= 'Z')
//		            && !(ch >= 'a' && ch <= 'z')
//		            && !(ch >= '0' && ch <= '9')
//		            && ch != ' ') {
//
//		        count++;
//		    }
//		}
//
//		System.out.println("Special characters: " + count);
		
/// 7. Write a Java program to print the first character of a String.

//		String str = "Hello";
//
//		char first = str.charAt(0);
//
//		System.out.println("First character: " + first);
	
/// 8. Write a Java program to print the last character of a String.	
		
//		String str = "Hello world";
//		char last = str.charAt(str.length() -1);
//		
//		System.out.println("Last character : " + last);
		
		
/// 9. Write a Java program to print the ASCII values of all characters in a String.

//		String str = "Java";
//		for(int i = 0; i < str.length(); i++) {
//			
//			char ch = str.charAt(i);
//			
//			int ascii = ch;
//			System.out.println(ch + " = " + ascii);
//		}
		
		
/// 10. Write a Java program to print the index of each character in a String.

//		String str = "Java";
//		for(int i = 0; i < str.length(); i++) {
//			
//			char ch = str.charAt(i);
//			System.out.println(ch + " = " + i);
//		}
		
		

/// 11. Write a Java program to separate vowels and consonants in a String.

//		String str = "Krushna gore";
//		String vowels = "";
//		String consonants = "";
//		
//		str = str.toLowerCase();
//		
//		for(int i = 0; i < str.length(); i++) {
//			
//			char ch = str.charAt(i);
//			
//			if(ch >= 'a' && ch <= 'z') {
//				
//				if(ch == 'a' || ch == 'e' || ch == 'i'
//					|| ch == 'o' || ch == 'u') {
//					
//					vowels = vowels + ch;
//				} else {
//					consonants = consonants + ch;
//					
//				}
//			}
//		}
//		
//		System.out.println("vowels : " + vowels);
//		System.out.println("consonants : " + consonants);
		
	
		
/// 12.  Write a Java program to convert a String into lowercase without
/// using the toLowerCase() method.

		String str = "JAVA PROGRAMMING";

		String result = "";

		for(int i = 0; i < str.length(); i++) {

		    char ch = str.charAt(i);

		    if(ch >= 'A' && ch <= 'Z') {

		        ch = (char)(ch + 32);
		    }

		    result = result + ch;
		}

		System.out.println("Lowercase String: " + result);
		

	}
}
