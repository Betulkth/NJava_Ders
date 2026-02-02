package com.neotech.lesson23;

public class Degree {

	/*
	 * 
	 * Create a class 'Degree' having a method 'needed' that prints
	 * "To get a degree you need high school diploma".
	 * 
	 * 
	 * Class 'Degree' has 2 subclasses namely 'Bachelors' and Masters’. In Masters
	 * class override method 'getPrerequisite’. Call the method by creating an
	 * object of each of the three classes.
	 */
	
	
	public void needed() {
		System.out.println("To get a degree from high school you need high school diploma");
	}
	


}
class Bachelors extends Degree{
	
	public void needed() {
		System.out.println("To sign in Bachelors you need high school diploma");
	}
	
	
}
class Masters extends Degree{
	public void needed() {
		System.out.println("To sign in Master you need Bachelors diploma");
	}
	
}
