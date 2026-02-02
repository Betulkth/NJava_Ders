package com.neotech.lesson06;

import java.util.Scanner;

public class ScannerTekrar {

	public static void main(String[] args) {
		
		//1
		
		System.out.println("What is your name?");
		
		Scanner input = new Scanner(System.in);
		String isim = input.next();
		
		System.out.println("Your name is " + isim);
		
		//2
		
		System.out.println("How old are you?");
		int age = input.nextInt();
		
		System.out.println("Your age is " + age);
		
		System.out.println("Is it raining outside?");
		boolean isRaining = input.nextBoolean();
		
		if(isRaining) {
			System.out.println("It is raining outside, don't forgert your umbrella!");
		} else {
			System.out.println("It is not raining ");
		}
		
		System.out.println("What is your husband salary?");
		
		double salary = input.nextDouble();
		System.out.println("Your husband salary is " + salary + " for a year!");
		
		
		input.close();
		
		
		
		
	}
}
