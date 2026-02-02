package com.neotech.lesson07;

import java.util.Scanner;

public class Homework {

	public static void main(String[] args) {
		

//    Allow user to enter grade and then provide explanation: 
//	A-Excellent, 
//	B-Good, 
//	C-Average, 
//	D-Bad, 
//	any other grade --> Not Acceptable.
//	At the end your program should print which grade was entered by the user with explanation.
		
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter your grade:");
		String grade = input.next();
			
		if(grade.equalsIgnoreCase("A")) {
			System.out.println("The grade you entered is " + grade + " which means: Excellent");
		} else if(grade.equalsIgnoreCase("B")) {
			System.out.println("The grade you entered is " + grade + " which means: Good");
		} else if(grade.equalsIgnoreCase("C")) {
			System.out.println("The grade you entered is " + grade + " which means:Average");
		} else if(grade.equalsIgnoreCase("D")) {
			System.out.println("The grade you entered is " + grade + " which means:Bad");
		} else {
			System.out.println("Not Acceptable");
		}
	
		
	// 2nd Way:
		
//      char grade = input.next().charAt(0);
//		if (grade == 'A' || grade == 'a')
//		{
//			System.out.println("A-Excellent!");
//		}
//		else if (grade == 'B')
//		{
//			System.out.println("B-Good");
//		}
//		else if (grade == 'C')
//		{
//			System.out.println("C-Average");
//		}
//		else if (grade == 'D')
//		{
//			System.out.println("D-Bad");
//		}
//		else
//		{
//			System.out.println("Not Acceptable!");
//		}


		
	// 3rd Way:
		
//		Scanner input = new Scanner(System.in);
//		System.out.println("Please enter your grade:");
//		char grade = input.next().charAt(0);
	
//		switch(grade) {
//		case 'A':
//		case 'a':  // In Switch we can not use the && operators
//			System.out.println("A - Excellent");
//			break;
//		case 'B':
//		case 'b':
//			System.out.println("B - Good");
//			break;
//		case 'C':
//		case 'c':
//			System.out.println("C - Average");
//			break;
//		case 'D':
//	    case 'd':
//			System.out.println("D - Bad");
//			break;
//			default:
//				System.out.println("Not Acceptable");
//		}
	
	
	
	
	
	
	}

}
