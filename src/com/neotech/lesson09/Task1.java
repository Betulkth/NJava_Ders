package com.neotech.lesson09;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		
		/* ask the user: guess the number
		 * your lucky number is 5
		 * as long as the entered number is not 5, wee keep trying
		 * once the number is correct, we print :You are the winner!
		 */
		
		
		int myLuckyNumber = 5;
		int userGuess;
//		
		Scanner scan = new Scanner(System.in);
//		
		//using while loop
		
//		System.out.println("Guess my Lucky Number: ");
//		userGuess = scan.nextInt();
//		
//		while(userGuess != myLuckyNumber) {
//			System.out.println("Nope! Try again!");
//			userGuess = scan.nextInt();
//		}
//		
//		System.out.println("You got it, you are the winner!");
		
		
		
		//using do-while loop
		
// do while seems to be a better fit here		
		
		// int guesCount = 1;
		
		do {
			// if(guessCount == 3){
			//} syso("You are out");
			//break;
			
			System.out.println("Guess my lucky number:");
			userGuess = scan.nextInt();
			
		} while (userGuess != myLuckyNumber);
		
		System.out.println("You got it, you are the winner!");

	}

}
