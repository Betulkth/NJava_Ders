package com.neotech.lesson03;

public class ModulusOperatorKalan {

	public static void main(String[] args) {
		
		int a = 13;
		int b = 5;

		int div = a / b; // 2 --> what is after decimal point is lost
		System.out.println(div);

		
		// remainder -> 13/5=2 -> 2*5=10 -> 13-10=3
		int remainder = 13 % 5;
		System.out.println(remainder);

		
		// dividing doubles
		double d1 = 13;
		double d2 = 5;

		double res = d1 / d2;
		System.out.println(res);
		

		// Last Explanation
		int num1 = 17; // I have 17 cars
		int num2 = 4; // I want to divide it to my 4 kids
		

		int rem = num1 % num2;
		System.out.println(rem);

		// 17/4=4 --> 4*4=16 --> 17-16=1
		// One car is not given to my kids. I got it :)

	}

}
