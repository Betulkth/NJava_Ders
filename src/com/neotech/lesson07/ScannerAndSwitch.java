package com.neotech.lesson07;

import java.util.Scanner;

public class ScannerAndSwitch {

	public static void main(String[] args) {
		
		// Ask a user to enter their country
		// then print the language they speak
		
		Scanner myScanner = new Scanner(System.in);
		System.out.println("Where are you from?");
		String country = myScanner.nextLine();
			
		
		// using switch
		switch(country) {
		case "Albenia":
		case "Kosovo":
		System.out.println("You speak Albanian");
		break;
		case "USA":
		case "UK":
		case "Australia":
			System.out.println("You speak English");
			break;
			default:
				System.out.println("I will have to add that to the switch ");
		break;
		}
		
//		NOT 1:
		//how to handle case differences. Ex: UK vs uk vs Uk vs uK
	    //before I use the variable in switch() I could convert the input to lowercase and create the cases using only lowercase for the else if: we can use equalsIgnoreCase()

//		NOT 2:
		//.equals() is only for Strings and it compares the content of the String

		//.equalsIgnoreCase() it is same as .equals() but it is case insensitive. 
	    // UK == uk == uK == Uk
		
		// Equals can use only with String - (If-Else) 
	
		// using if - else if - else 
		if(country.equals("Albania") || country.equals("Kosovo")) {
			System.out.println("You speak Albanian");
		} else if(country.equals("USA") || country.equals("UK") || country.equals("Australia")) {
			System.out.println("You speak English");
		} else {
			System.out.println("I will have to add that to the switch");
		}
		
		
		
		
		
		
		
		

	}

}
