package com.neotech.lesson24;

public class FinalExamples {
	
	/*
 	Create a class FinalExamples that has one final String variable with an initial value and 
	one final method printVariable().
	
	In the main method create an object of FinalExamples class and try to reassign a value to 
	instance variable.
	
	Create a sub class of FinalExamples named ChildClass and try to override the 
	printVariable() method.
 
 */

	public final String str = "Today is Thursday";
	
	
	public static final void  printVariable() {
		System.out.println("Final method");
	}

	
	
	
	
	
	public static void main(String[] args) {
		
		FinalExamples obj = new FinalExamples();
		
		//obj.str = "bhb";
		
		// we can not chance final variable
		
		printVariable();

		
		
		
	}
	
	
}

class ChildClass extends FinalExamples{
	
	// overloading
	public static final void  printVariable(String name) {
		System.out.println("Final method from child class");
	}
	
	// we can not overriding final method
//	public final void  printVariable() {
//		System.out.println("Final method");
//	}
	
	
}