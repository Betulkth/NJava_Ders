package com.neotech.lesson15;

public class CalculaterWithReturn {
	
	// add two numbers
	
	int add(int a, int b) {
		//return a + b;
		
		 int result = a + b;
		return result;
		
	}
	
	int multiply (int a, int b) {
		return a * b;
	}
	
	
	double divide(double a, double b) {
		return a / b;
	}
	
	int giveMeSomething() {
		return 10;
	}
	
	void dontGiveMeAnything() {
		System.out.println("nothing is sent back!");
	}
	
	// create a method that gets 3 doubles and returns their average
	
	double average(double a, double b, double c) {
		return (a + b + c) / 3;
		
		// double result = (a + b + c) / 3;
		// return result;
	}
	
	// create a method that receives(almak) an integer but returns a string
	
	String transform (int a){
		return("your number is " + a);
	}
		
	}
	
	
	

