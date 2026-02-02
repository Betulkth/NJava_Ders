package com.neotech.lesson22;

public class CalculateArea {

//	Create a class named CalculateArea in which you should create three methods (with the same name )
//	that will calculate the area (volume) of  
//	* Rectangle
//	* Square 
//	* Box
//
//	For Rectangle give 2 sides
//	For Square give 1 side
//	For Box give 3 sides
//
//	Use a separate class to test your code
	
	
	/**This method returns the area of a square given its side.
	 * 
	 * @param a
	 */
	static void area (double a) {
		double result = a;
		System.out.println(result + " the area of the Square");
	}
	
	/**This method returns the area of a rectangle given two sides
	 * 
	 * @param a
	 * @param b
	 */
	static void area (double a, double b) {
		double result = a*b;
		System.out.println(result + " the area of the Rectangle");
	}
	
	/**This method returns the area of the box given its three sides
	 * 
	 * @param a
	 * @param b
	 * @param c
	 */
	static void area (double a, double b, double c) {
		double result = a*b*c;
		System.out.println(result+ " the area of the Box");
	}
	
	
	
	
	
	
	
	
	
}
