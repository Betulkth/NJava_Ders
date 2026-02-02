package com.neotech.lesson10;

import java.util.Scanner;

public class Homework3Lesson9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		String answer;
		
		for(int i = 0; i < 10; i++) {
			System.out.println("Do you want to apply for a credit card?");
			answer = scan.next();
			
			if(answer.equalsIgnoreCase("yes")) {
				System.out.println("Perfect, lets do it!");
				break;
			}
		}
		
		
		
		

	}

}
