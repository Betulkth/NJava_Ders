package com.neotech.lesson23;

public class Employee {

	// OVERRIDING //
	
	double salary;
	
	void getPaid() {
		System.out.println("The employee salary is: " + salary);
	}
	
	
}

class Contractor extends Employee{
	
	double hourlyRate;
	
	void getPaid() {
		System.out.println("The contractor hourly rate is: " + hourlyRate);
	}
	
		
}

// ayni method ismi her bir farkli kisi icin farkli hesaplama yapiyor: overrriding

class FullTimeEmployee extends Employee{
	
	
	
}