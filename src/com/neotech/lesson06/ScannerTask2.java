package com.neotech.lesson06;

import java.util.Scanner;

public class ScannerTask2 {

	public static void main(String[] args) {
		
		// Write a program that asks user to enter two numbers
		// and prints which one is larger.

		int number1, number2;
		
		Scanner input;
		
		input = new Scanner(System.in);
		
		System.out.println("Please enter the first number:");
		number1 = input.nextInt();
		
		System.out.println("Please enter the second number:");
		number2 = input.nextInt();
		
		System.out.println("Your numbers are: " + number1 + "," + number2);
		
		if (number1 > number2) {
			System.out.println(number1 + " is greater than " + number2);
		} else if (number2 > number1) {
			System.out.println(number2 + " is greater than " + number1);
		} else {
			System.out.println("Your numbers are the same");
		}
		
		input.close();
	
		
		
		
		
		
	}

}
