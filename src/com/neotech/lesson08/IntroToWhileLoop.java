package com.neotech.lesson08;

import java.util.Scanner;

public class IntroToWhileLoop {

	public static void main(String[] args) {
		
		// print numbers from 1 to 10
		
		int num = 1;
		                     // to avoid a loop that runs forever (infinite loop) we need a control variable
		while (num < 11) {  // this will go until this condition become a false statement
			System.out.println(num + " ");  //same as num <= 10
			num++;  //this makes sure that my num keeps increasing so that the loop ends at some point
		}
		
		
		num = 1;
		while(num < 11) {
			System.out.println(num++ + " ");
		}
		
		//another way to do the same thing
		
				num = 1;
				while (num < 11)
				{
					System.out.print(num++ + " ");
				}
				
		// How I enter 5 numbers from the console
				
		Scanner scan = new Scanner(System.in);
		int var = 5;
	    int n;
		
		//idea 1: start with 1, while var <=5 perform the action (++)
		//idea 2: start with 5, while var >5 perform the action (--)
		
		while(var > 0) {
			System.out.println("Enter a number: ");
			n = scan.nextInt();
			System.out.println("The number is: " + n);
			var--;
		}
		
		// int num  = 1;
		//while(num <= 5){
//		System.out.println("Enter a number: ");
//	    n = scan.nextInt();
//	    System.out.println("The number is: " + n);
//	    num++;
//        }
		
		
		
		
		
		
		
		
		
		

	}

}
