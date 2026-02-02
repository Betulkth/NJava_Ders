package com.neotech.lesson09;

import java.util.Scanner;

public class HomeworkJava09 {

	public static void main(String[] args) {
		/*
		 * 1. Print 5 times this statement: "I love Neotech"
           2. Write a program that asks user to enter his/her username and password until user enters them correctly.
           3. Print numbers from 1 to 50 except those that are divisible by 3.
           
		 */
		
		
		// 1:
//		for(int i = 1; i <= 5; i++) {
//			System.out.println("I love NeoTech!");
//		}
//		
		System.out.println("-------------------------------------------------");
		
		
		// 2:
		
		Scanner input = new Scanner(System.in);
		String correctUsername = "admin";
		String correctPassword = "password";
		boolean login = false;
		
		while(!login) {
			System.out.println("Please enter Username:");
			String username = input.nextLine();
			
			System.out.println("Please enter Password:");
			String password = input.nextLine();
			
			if(username.equals(correctUsername) && password.equals(correctPassword)) {
				System.out.println("Login succesfull");
				login = true;
			} else {
				System.out.println("Incorrect username or password, please try again");
			}
			
		}	
			System.out.println("-------------------------------------------------");
			
			
		// 3: Print numbers from 1 to 50 except those that are divisible by 3.
			
//			for(int a = 1; a<=50; a++) {
//				if(a % 3 == 0) {
//					continue;
//				}
//				System.out.print(a + " ");
//			}
//			
//		

	}

}
