package com.neotech.lesson07;

import java.util.Scanner;

public class SwitchTas2 {

	public static void main(String[] args) {
			
		
		/* Example 1:
		 * Using scanner class create calculator. Allow user to enter 2 numbers and operator (+,-,*,/). Based on operator provide the result to user.
		 */
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Please enter 2 numbers and operator(+, -, *, /):");
		int number = input.nextInt();
		char operator = input.next().charAt(0);
		int sum;
	
		if(operator == '+') {
			System.out.println("..");
		}
		
		
	}

}
