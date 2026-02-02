package com.neotech.lesson03;

public class ArithmeticOperators {

	public static void main(String[] args) {

		int num1, num2; // declaring 2 variables

		num1 = 23; // initialization
		num2 = 5;

		// declaring a variable and assigning the sum of two numbers
		// first doing the calculation, then assigning

		int add = num1 + num2; // addition
		int sub = num1 - num2; // subtraction
		int mult = num1 * num2; // multiplication
		int div = num1 / num2; // division, removes after decimal point

		System.out.println(add);
		System.out.println(sub);
		System.out.println(mult);
		System.out.println(div);
		
		double d1, d2;
		d1 = 23;
		d2 = 5;

		double doubleResult = d1 / d2;
		System.out.println(doubleResult);
		
		// dividing two integers, the result is 4
		// assigning 4 to a double variable
		
		double intResult = num1 / num2;
		System.out.println(intResult);


	}

}
