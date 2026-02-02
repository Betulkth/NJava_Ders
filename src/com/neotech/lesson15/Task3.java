package com.neotech.lesson15;

public class Task3 {

//  ➔ Create a method that will say Hello in a different language based on the 
//	   country that will passed when method is executed.
	
	
	void sayHello(String country) {
		
		switch(country) {
		case "USA":
		case "UK":
			System.out.println("Hello!");
		break;
		case "Turkiye":
			System.out.println("Merhaba");
		break;
		case "Mexico":
			System.out.println("Hola!");
		break;
		default:
			System.out.println("I don't know how to say Hello for this " + country);
		break;
		
		}
		
		
		
		
		
		
		
		
		
	}
	
}
