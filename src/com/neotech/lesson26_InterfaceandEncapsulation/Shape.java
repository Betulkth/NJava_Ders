package com.neotech.lesson26_InterfaceandEncapsulation;

public interface Shape {

//	Create an Interface 'Shape' with undefined methods as calculateArea and 
//	calculatePerimeter. Create 2 classes Circle & Square that implements 
//	functionality defined in the Shape Interface. Test your code.
	
	void calculateArea(int radius);

	void calculatePerimeter(int rad);

	/*
	 * Circle area = radius * radius * Math.PI; 
	 * Circle perimeter = 2 * radius * Math.PI; 
	 * Square area = length * length; 
	 * Square perimeter = 4 * length
	 */

}

class Circle implements Shape {

	public void calculateArea(int radius) {
		System.out.println("This method calculates the area of Circle" + radius * radius * Math.PI);
	}

	public void calculatePerimeter(int rad) {
		System.out.println("This method calculates the perimeter of Circle" + 2 * rad * Math.PI);

	}

}

class Square implements Shape {

	public void calculateArea(int radius) {
		System.out.println("This method calculates the area of Square");
	}

	public void calculatePerimeter(int rad) {
		System.out.println("This method calculates the perimeter of Square");

	}

}