package com.neotech.lesson15;

import java.util.Scanner;

public class Homework {

// task

//	1) number
//	2) number
//	3) operator(-,+,*,/)
//	* Sample output:
//	calculator(6, 3, “+”) --> 9
//	calculator(6, 3, “-”) --> 3
//	calculator(6, 3, “*”) --> 18
//	calculator(6, 3, “/”) --> 2

	int calculator(int a, int b, String operator) {

		if (operator.equals("+")) {
			return a + b;
		} else if (operator.equals("-")) {
			return a - b;
		} else if (operator.equals("*")) {
			return a * b;
		} else {
			return a/ b; 
		} 
		
		
	}

	public static void main(String[] args) {

		Homework math = new Homework();
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter 2 number and 1 operator:(+,-,*,/) First number:");
		int num1 = input.nextInt();
		
		System.out.println("Please enter the second number:");
		int num2 = input.nextInt();
		
		System.out.println("Please enter the operator(+,-,*,/)");
		String operator = input.next();
		
		if(operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/") ) {
			
			System.out.println(math.calculator(num1, num2, operator));
			
		} else {
			System.out.println("It is not a valid operator");
		}
		
		
		// get first int (a)
		// get second int (b)
		// get operator (+, -, *, /)
		// check if operator is one of those
		// if NOT make them reenter
		
		
		

	}

}
