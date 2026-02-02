package com.neotech.lesson20;

public class CarDemo {

	public static void main(String[] args) {
	
		Car c1 = new Car();
		
		c1.make = "Toyota";
		c1.model = "ForRunner";
		c1.year = 2024;
		c1.printDetails();
		
		Car c2 = new Car("Honda", "Civic", 2024);
		c2.printDetails();
		

	}

}
