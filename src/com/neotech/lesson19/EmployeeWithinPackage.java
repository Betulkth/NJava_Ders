package com.neotech.lesson19;

public class EmployeeWithinPackage {

	
	
	
	
	public static void main(String[] args) {

	Employee.company = "Neotech";	// -> static methodu cagirdik ancak sinif ismi ile cunku baska bi siniftayiz
		
	Employee emp1 = new Employee();
	
	emp1.name = "Sinem";
	emp1.lastName = "Tok";
	emp1.salary = 150000;
//	emp1.ssn -> is it not gonna work -> errr : field is not visible 
		
		
	// for variables --> within the same package we can see all, EXCEPT private elements
	
	emp1.method1();
	emp1.method2();
	emp1.method3();
	// not method4() -> private is not visible too
		
	
		
		
		
		
	}

}
