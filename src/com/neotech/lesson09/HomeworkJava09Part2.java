package com.neotech.lesson09;

import java.util.Scanner;

public class HomeworkJava09Part2 {

	public static void main(String[] args) {
		// 4. Create a program that will be asking user to apply for a credit card 10 times.
        //    As soon you get an "yes" from a user program should stop asking.

//	Scanner input = new Scanner(System.in);
//	
//	
//	
//	for(int i = 1; i <= 10; i++) {
//		System.out.println("Please enter 'Yes' if you would have a credit card:");
//		String answer = input.next();
//		
//		if(answer.equals("yes") || answer.equals("Yes")) {
//			System.out.println("Conguralitions, your credit card approved!");
//			break;
//			
//		} else if(i == 10) {
//			System.out.println("Soory you have reached the maximum number of answering");
//		}
//		
		
		// 2nd way
		Scanner scanner = new Scanner(System.in);
        int attempts = 0;

        while (attempts < 10) {
            System.out.println("Would you like to apply for a credit card? (yes/no): ");
            String response = scanner.next().toLowerCase();

            if (response.equals("yes")) {
                System.out.println("Congratulations! Your credit card application is accepted.");
                break;
            } else {
                attempts++;
                if (attempts == 10) {
                    System.out.println("Sorry, you have reached the maximum number of attempts.");
                }
            }
        }

		
		
		
	}
	
	
	
	
	
  }

