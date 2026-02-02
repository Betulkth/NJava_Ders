package com.neotech.lesson03;

public class StringConcatenation {

	public static void main(String[] args) {
		
		String language = "Python";

		System.out.println("I love Java");
		System.out.println("I love " + language);
		
		// String + number
		System.out.println("I am scared of " + 13);
		
		String s3 = "I am " + 2;
		System.out.println(s3); // I am 2

		String s4 = s3 + 5;
		System.out.println(s4); // I am 25

		// Order of operations in a String
		System.out.println("I have " + 2 + 2 + " cats!");  // I have 22 cats!
	}

}
