package com.neotech.lesson06;

import java.util.Scanner;

public class Homework4 {
	public static void main(String[] args) {
		

			/* Example 1:
			 * 
			 * ➔ Write a program for user to enter his/her birth month. Based on the
			 * month define the season.
			   Example: if user is born in June, July or August → season = ”Summer”.
			   At the end of the program we should see output as “You were born
			   ______”.
			 */
			
	
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter your birth month:");
		
		String birthMonth = input.next();
		
		System.out.println("You were born " + birthMonth);
		
		
		if(birthMonth.equals("january") || birthMonth.equals("february") || birthMonth.equals("march")) {
			System.out.println("Season = Winter");
		} else if(birthMonth.equals("april") || birthMonth.equals("may") || birthMonth.equals("june") ) {
			System.out.println("Season = Spring");
		} else if(birthMonth.equals("july") || birthMonth.equals("august") || birthMonth.equals("september")) {
			System.out.println("Season = Summer");
		} else if(birthMonth.equals("october") || birthMonth.equals("november") || birthMonth.equals("december")) {
			System.out.println("Season = Winter");
		} else {
			System.out.println("This is not a month");
		}
		
		
		
		
		//Example 2:  Write a program that calculates the sum of two numbers entered by the user.
		
//		Scanner input = new Scanner(System.in);
//		
//		
//		System.out.println("Please enter 2 number:");
//		int num1 = input.nextInt();
//		System.out.println("The number you put: " + num1);
//		
//		System.out.println("Please enter second number:");
//		int num2 = input.nextInt();
//		System.out.println("The number you put " + num2);
//		
//		System.out.println("Sum of your two numbers is: " + (num1 + num2));
//		
//		
//		input.close();
//		
		
		
	}

}
