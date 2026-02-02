package com.neotech.lesson06;

import java.util.Scanner;

public class ScannerTask1 {
public static void main(String[] args) {
	
    //	Write a program that asks user to enter first name and 
	// then last name. At the end system should display user's full name.
	
	Scanner input = new Scanner(System.in);
	
	System.out.println("What is your fullname?");
	String FirstName = input.next();
	String LastName = input.next();
	
	System.out.println("Your name is: " + FirstName + " " + LastName);
	
	System.out.println("Enter your first name, age, and gender:");
	String NameFirst = input.next();
	int age = input.nextInt();
	String Gender = input.next();
	
	System.out.println("Your name is: " + NameFirst + " age is: " + age + " gender is: " + Gender);
	
	
	input.close();
	
	
	
}
}
