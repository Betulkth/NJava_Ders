package com.neotech.lesson06;

import java.util.Scanner;

public class Homework2 {
	public static void main(String[] args) {
		
		  /* ➔ Write a program that will read three inputs of scores (quiz, mid term, and
		   *  final scores) and determine the grade based on the following rules:
					◆ if the average score >=90 → grade=A
					◆ if the average score >= 70 and <90 → grade=B
					◆ if the average score>=50 and <70 → grade=C
					◆ if the average score<50 → grade=F
		 */
					
		// 1st Way
		
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter your exam result:");
		
		
		String result;
		int point = input.nextInt();
		
		if(point <50) {
			result = "Grade = F";
		} else if(point >= 50 && point <70) {
			result = "Grade = C";
		} else if (point >= 70 && point <90) {
			result = "Grade = B";
		} else if (point <= 90) {
			result = "Grade = A";
		} else {
		    result = "Invalid number, please try again";
		}
		
		System.out.println("Your exam result is " + result);
		
		// 2nd Way
		
//		int result = input.nextInt();
//		
//		if(result < 50) {
//			System.out.println("Grade = F");
//		} else if(result >= 50 && result <70) {
//			System.out.println("Grade = C");
//		} else if (result >= 70 && result <90) {
//			System.out.println("Grade = B");
//		} else if (result <= 90) {
//			System.out.println("Grade = A ");
//		} else {
//			System.out.println("Invalid number");
//		}
	
		
	
	     input.close();
	}
}
