package com.neotech.lesson19_1;

import com.neotech.lesson19.Employee;

public class EmployeeOutsidePackage {

	public static void main(String[] args) {
		
		Employee.company = "Neotech"; // -> static tanimladigimiz sinifi import etmemiz lazim. Ancak o sinif public degilse import edemeyiz
		
		// i can even create an other class object here. because i import that class and it is not private or protected..!

		Employee emp3 = new Employee();
		
		emp3.name = "Sufian";
//		emp3.lastName ="";  //protected, not visible from outside
//		emp3.salary = 150000; // default, so we cannot see it from here
//      emp3.ssn = 12345; // this is private, we can only access it from the same class
		
		
		//methods:
		
		emp3.method1();
//		emp3.method2();  -> not visible, can not be access from here
//		emp3.method3();  ->     "
//		emp3.method4();  ->     "
		
		
		
		
		
		
		
		
	}

}
