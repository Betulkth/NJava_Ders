package com.neotech.lesson27;

public class WrapperClasses {

	public static void main(String[] args) {

		// primitive
		int num = 10;

		// object
		Integer number1 = new Integer(20); // boxing -> putting an primitive integer type
		// into an 'Integer object'
		// we also have integer class

		int num2 = number1.intValue(); // unboxing -> getting value from the 'Integer object 
		                              // to an integer primitive data type

		Integer number2 = 20; // auto boxing

		int num3 = number2; // auto unboxing

		// what the max value that can be assigned to an int?

		System.out.println(number2.MAX_VALUE);
		// since they are static
		System.out.println(Integer.MIN_VALUE);

		Byte b1 = 25; // auto boxing
		// it is automatically putting primitive byte into a Byte object

		Double d1 = 5.5;
		double d2 = d1; // unboxing
		System.out.println(d1);

		Character c1 = '%';
		char c2 = c1; // unboxing

		Boolean boolean1 = true;
		boolean boolean2 = boolean1; // unboxing

		

	}

}
