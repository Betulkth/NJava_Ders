package com.neotech.lesson26_InterfaceandEncapsulation;

public class Employee {

	private String name;
	private int age;
	double salary;
	
	// we put the variables as private - 
	// I can only access them from within the class
	
	// there can be 2 situations:
	
	// 1. Someone needs to get the value of parameter
	             // we will create getter
	// 2. someone needs to set the value of a parametee
                // we will create setter
	
	// getter and setter are METHODS
	
	// for every variable I can define a getter and a setter
	// but it is NOT required
	
	
	// make a getter method
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public double getSalary() {
		return salary;
	}
	
	// make a setter method
	// setter will not return anything
	
	
	
	/**Requirements:
	 * If you want to be able to set the name,
	 * you have to send a string that is not empty
	 * and is at least 2 characters
	 * @param name
	 */
	
	public void setName(String name) {
		
		
		//I want to allow this only if the string sent
		//is not empty and is at least 2 characters
	if(!name.isEmpty() && name.length() >= 2) {
		
		this.name = name;
	}	
		
	}
	
	
		public void setAge(int age) {
		this.age = age;
	}
	
	
	
	public void setSalary(double Salary) {
		this.salary = salary;
	}
	
	
	
	
	
	
	
	
}
