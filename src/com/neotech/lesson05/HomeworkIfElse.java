package com.neotech.lesson05;

public class HomeworkIfElse {
	
	public static void main(String[] args) {
		
//		1. Create a Java program and name it DoubleComparison.
//		Declare 2 double values and if the value of first the variable is higher then the second,
//		print “Double value __ is larger than __ .”
//		Otherwise print...
//		
		
		double a = 84.45;
		double b = 19.65;
		
		if(a > b) {
		System.out.println("Double value " + a + " is larger than " + b);	
		} else {
			System.out.println("...");
		}
		
/*Homework 1: 

Write a java program to check if a patient has allergies.
    If the patient does not have allergies print "You’re healthy!".
    If the patient has allergies, check if it is a peanut allergy, lactose allergy, bee allergy or seafood allergy 
    and print a statement telling the patient 
    "Don’t eat ___". (fill the line with the food names – peanut, seafood etc.)
  
 */
	
		boolean allergy = true;
		boolean peanutAllergy = false;
		boolean lactoseAllergy = true;
		boolean beeAllergy = true;
		boolean seaFoodAllergy = true;
		
		
		
		if(allergy) {
			System.out.println("You have allergy");
			if(peanutAllergy) {
				System.out.println("You are allergic to peanut, do not eat peanut!");
			} if (lactoseAllergy) {
				System.out.println("You are allergic to milk, do not drink milk!");
			} if(beeAllergy) {
				System.out.println("You are allergic to bee, stay away from the bees!");
			} if(seaFoodAllergy) {
				System.out.println("You are allergic to fish, do not eat fish!");
			}
			
			
		} else {
			System.out.println("You're healty ");
		}
		
		
		/*
		 * Homework 2:
Write a program to implement following logic using
if-else if-else statement:
    if hour is less than 12 noon, greet with Good Morning
    if hour is greater than or equal 12 noon but less than 3 pm, greet with Good Afternoon
    if hour is greater than or equal to 3 pm, greet with Good Evening
 
*Interview Question:
    Write a Java Program to check whether number is Even or Odd.
		 */
		
		// hour < 12
		//  12 <= hour < 15
		// hour < 15
		// hour >= 15
		
		int hour = 15;
		
		if(hour < 12) {
			System.out.println("Good morning!");
		} else if (hour < 15) {
			System.out.println("Good afternoon");
		} else {
			System.out.println("Good evening!");
		}
		
		
		int number = 457;
		
		if(number % 2 == 0 ) {
			System.out.println("This number EVEN!");
		} else {
			System.out.println("This number ODD!");
		}
		
		if(number % 2 == 1) {
			System.out.println("This number ODD!");
		} else {
			System.out.println("This number EVEN!");
		}
		
		int remainder = number % 2;
		
		if(remainder == 0) {
			System.out.println("This number EVEN!");
		} else {
			System.out.println("This number ODD!");
		}
		
		
		
	}

}
