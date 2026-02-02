package com.neotech.lesson06;

import java.util.Scanner;

public class HomeworkScanner {

	public static void main(String[] args) {

		
//		Example 1:
//		    Ask the user to enter the height in inches. Person should be classified as one of the following:
//			• short (under 60 inch)
//			• medium (between 60 -72 inch)
//			• tall (over 72 inch)
		
		
		//int height;
		//height = scan.nextInt();   -> Bu sekilde de tanimalanabilir
		
		
		
//		System.out.println("Please enter your height in inches: ");
//		Scanner input = new Scanner(System.in);
//		int height = input.nextInt();
//		
//		if(height > 0 && height < 60) {
//			System.out.println("Your height is in the range of Short Height");
//		} else if(height >= 60 && height < 72) {
//			System.out.println("Your height is in the range of Medium");
//		} else if(height >= 72) {
//			System.out.println("Your height is in the range of Tall");
//		} else {
//			System.out.println("Invalid number");
//		}
//		
		
		
//		Scanner height = new Scanner(System.in);
//		System.out.println("Please enter your height in inches:");
//		int inch = height.nextInt();
//		
//		String Result = " ";
//		if(inch > 0 && inch < 60) {
//		Result = "Short";
//		} else if(inch >= 60 && inch <72) {
//			Result = "Medium";
//		} else if(inch >= 72) {
//			Result = "Tall";
//		} else {
//			
//		}
//		System.out.println("Your height is: " + Result);

		
//		Example 2:
		
//		    Write a program that will ask for the day (a number from 1-7). Print whether it is a weekend or weekday.
//			If any day from 1-5 → output "It is a weekday"
//			Any day from 6-7 → output "It is a weekend",
//			Any other day → output "Invalid day"

		System.out.println("Please enter which day is today of the week?");
		Scanner weekDays = new Scanner(System.in);
		int day = weekDays.nextInt();
		String Result = "";
		
		if(day >= 1 && day <=5 ) {
			Result = "a weekday!";
		} else if (day >= 6  && day <= 7 ) {
			Result = "a weekend!!";
		} else {
			Result = "It is not a valid day";
		}
		System.out.println("Today is: " + Result );
		
	
		
	}

}
