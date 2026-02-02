package com.neotech.lesson12;

public class Task3 {

	public static void main(String[] args) {
		

		//** Create an array of integers and calculate the largest element in the array

		
		
		int [] numbers = {5, 15, 20, 30, 50, 10, 75, 40, 11};
		
		// first way
		// lets assume the first number is the largest number
		
		int largest = numbers[0];
		
		for(int i = 0; i < numbers.length; i++) {
			
			if(numbers[i] > largest) {
				largest = numbers[i];
			}
		}
		
		System.out.println("The larbest number is: " + largest);
		
		
		// 2nd way
		
		int largest2 = numbers[0];
		
		for(int number : numbers) {
			if(number > largest2) {
				largest2 = number;
			}
		}
		
		System.out.println("The larbest number is: " + largest2);
		
		
	}

}
