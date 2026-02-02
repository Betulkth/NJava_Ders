package com.neotech.lesson23;

public class EmployeeTest {

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		emp.salary = 10000;
		emp.getPaid();
		
		Contractor c = new Contractor();	
		
		c.hourlyRate = 50;
		c.getPaid();
		
		FullTimeEmployee f = new FullTimeEmployee();
		
		f.salary = 300000;
		f.getPaid();
		
		
	}

}
