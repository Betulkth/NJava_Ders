package com.neotech.lesson10;

import java.util.Scanner;

public class HomeworkLesson9 {

	public static void main(String[] args) {
		// 2. Write a program that asks user to enter his/her username 
		// and password until user enters them correctly.

		
		String dbUser = "user";
		String dbPassword = "password";
		
		Scanner scan = new Scanner (System.in);
		
		String user;
		String password;
		boolean flag = true;
		
		// controlling the loop:
		// 1. using break to stop it
		// 2. controlling it with boolean
		
		
		do {
			System.out.println("Enter your username and password: ");
			user = scan.next();
			password = scan.next();
			
			if(user.equals(dbUser) && password.equals(dbPassword)) {
			System.out.println("You are logged  in");
			flag = false;
			break;
			}
			
			
		} 
		// while (true);
		while(flag);
		
		
		
		// 2nd way : while loop
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
