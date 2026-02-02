package com.neotech.lesson06;

import java.util.Scanner;

public class Homework6 {

	public static void main(String[] args) {
		
//		3. Create a Java program that will ask user to input city and temperature.
//	    Your program should convert Fahrenheit into celsius and print "The temperature is the city __ is __"
		
		String city;
		double f, c;
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter the city: ");
		city = input.nextLine();
		System.out.println("Now enter the temperature in Fahrenheit: ");
		f = input.nextDouble();
		
		// convert f -> c
		c = (f - 32) * 5/9; // knowing the exact formula is not required
		
		System.out.println("The temperature in " + city + " is " + c + " celcius!");

	}

}

// Benim cozme yontemi

//Scanner input = new Scanner(System.in);

//System.out.println("Please enter your city");
//String city = input.nextLine();
//
//System.out.println("Please enter the temperature of your city:");
//int temp = input.nextInt();
//
//System.out.println("The temperature is the " + city + " is " + temp + " C" ); 
//int celc;
//celc = 1;
//double convertF = (celc*33.8);

