package com.neotech.lesson16;

import java.util.Scanner;

public class StringMethodsOnTekrar {

	public static void main(String[] args) {
		
// String Manipulations: The Java platform provides the String Class to create and manipulate strings.
// String Methods:
// String class is ENCAPSULATED under java.lang package
		
		
		// String are objects. Every String that you create is actually an object of type String.
		// There are 2 ways to CREATE STRING OBJECT:
		
		// 1. By string literal:
		
		String str = "Hello world!";
		
		// 2. By new keyword:
		
		String s1 = new String ("HelloWorld");
		
		// 1. LENGTH METHOD:
		
		//This method returns the length of this string.
		
		// s1.length();
		
		String Str1 = new String("Welcome Student");
		String Str2 = new String ("Tutorials" );
		
		System.out.println("Length is: ");
		System.out.println(Str1.length());
		
		System.out.println(Str2.length());
		
		
		// 2. TO LOWER - UPPER CASE METHOD:
		// s1.toLowerCase();
		
		String lowcas = new String ("Welcome to happy world");
		
		System.out.print("Return value: ");
		System.out.println(lowcas.toLowerCase());
		System.out.println(lowcas.toUpperCase());
		
		
		// 3. CONCAT METHOD:
		//This method appends one String to the end of another.
		
		// String s1 = "Lets talk about the weather -> ";
		// s1 = s1.concat("Todays weather is hot!");
		// System.out.println(s1)
		// console:  Lets talk about the weather -> Todays weather is hot!
		
		
		// 4. EMPTY CHECK METHOD:
		//This method checks whether a String is empty or not. This method
		//returns true if the given string is empty, else it returns false.
		
		String str1 = "";
		
		boolean b = str1.isEmpty();
		System.out.println(b);
		
		//5. 
		/*
		 * String trim()
           This method returns a copy of the string, with leading and trailing
           whitespace omitted.
		 */
		
		
		// 6.
		/*
		 * boolean equals(String str)
		 * This method compares this String to another String.
		 */
		
		
		
		

		
		
		
		
		
		
		
		
		
		

	}

}
