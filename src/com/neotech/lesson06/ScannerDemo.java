package com.neotech.lesson06;

import java.util.Scanner;

public class ScannerDemo {
public static void main(String[] args) {
	
	Scanner input = new Scanner (System.in);
	
	System.out.println("What is your name:");
	
	String name = input.next(); //It will stop capturing input until the first space
	
	System.out.println("Your name is " + name);
	
	System.out.println("How old are you?");
	int age = input.nextInt();
	System.out.println("You are " + age + " years old");
	
	
	System.out.println("Is it raining outside?");
	boolean isRaining = input.nextBoolean();
	
	if(isRaining) {
		System.out.println("It is raining outside. Dont forget your umbrella!");
	} else {
		System.out.println("It is not raining.");
	}
	
	System.out.println("What is your salary?");
	double sallary = input.nextDouble();
	System.out.println("You are making " + sallary);
	
	
	input.close();
	
	
	
	
	
	
	
	
}
}
