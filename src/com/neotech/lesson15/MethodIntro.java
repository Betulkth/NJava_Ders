package com.neotech.lesson15;

public class MethodIntro {

	// this method does not return anything
	// it only prints on the screen
	// and it does not receive any parameters
	
	
	void greet() {
		System.out.println("Hello");
		System.out.println("How are you doing?");
		System.out.println("bye!");
	}
	
	void greet2(String name) { // burada String parametre tanimladik
		System.out.println("Hello " + name);
		System.out.println(name + ", How are you doing?");
		System.out.println(name + " bye!");
	}
	
	
	public static void main(String[] args) {
		
		// call greet method
		// greet(); this won't work, I need an object first
		
		
		
		MethodIntro intro = new MethodIntro(); // make an object
		intro.greet();
		
		intro.greet2("Betul");
		intro.greet2("Sinem");
	
		

	}

}
