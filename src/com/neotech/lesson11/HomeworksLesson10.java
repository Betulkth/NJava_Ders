package com.neotech.lesson11;

import java.util.Scanner;

public class HomeworksLesson10 {

	public static void main(String[] args) {
		// Homework 1:

//Ask the user to enter an integer and build the following pattern:
//Hint: Use scanner, if user entered number 5, there should be 5 rows.
//In the first row, 0 spaces, (2 * 5) - 1 stars
//In the second row, 1 spaces, (2 * 4) - 1 stars
//In the third row, 2 spaces, (2 * 3) - 1 stars
//In the fourth row, 3 spaces, (2 * 2) - 1 stars
//In the fifth row, 4 spaces, (2 * 1) - 1 stars
//
//*********
// *******
//  *****
//   ***
//    *
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = scan.nextInt();
		
		
		//outer loop
		for (int i = 0; i < num; i++)
		{
			//increment spaces with the increase in rows
			for(int j = 0; j < i; j++)
			{
				System.out.print("-");
			}
			
			
			//use this loop to print stars
			
			//I am incrementing, but using the condition here, 
			//I am always running less and less iterations because of i increasing
			for (int k = 1; k < 2*(num - i); k++)
			{
				System.out.print("*");
			}
			//this will create a new row
			System.out.println();
		}
		
		
		for (int i = 0; i < num;i++)
		{
			//loop to print spaces: now I need more spaces in the begining
			
			for (int j = num-1; j > i; j--)
			{
				System.out.print("-");
			}
			
			//this loop will print the starts
			
			
			
			System.out.println();
		}
		
		
		
		
		
		
		
		
		
		

	}

}
