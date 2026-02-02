package com.neotech.lesson18;

//▪ Create a Class called Employee:
// ▪ Create three variables: eID, salary and set the CEO to "Elion"
// ▪ CEO should be a static variable
// ▪ Create a method printInfo() that prints out the eID, salary and
// CEO of the object
// ▪ Create two objects of the class Employee
// ▪ Set the value of eID, salary for each of the objects
// ▪ Call the printInfo() method for both objects
// ▪ Change the CEO to "Ahmet"
// ▪ Call the printInfo() method for both objects

public class Employee {

	int eID;
	int salary;
	static String CEO = "Ellion";

	void printInfo() {
		System.out.println("Employee's eID: " + eID + " Salary: " + salary + " CEO: " + CEO);
	}

	public static void main(String[] args) {

		Employee e1 = new Employee();

		e1.eID = 123456;
		e1.salary = 1000000;
		
		
		e1.printInfo();
		
		Employee e2 = new Employee();
		
		e2.eID = 46897;
		e2.salary = 15000;
		e2.CEO = "Ahmet";
		
		e1.printInfo();
		e2.printInfo();  // burasi onemli bi nokta
		

	}

}
