package com.neotech.lesson26_InterfaceandEncapsulation;

public class EmployeeTest {

	public static void main(String[] args) {
	
		Employee emp = new Employee();
	
		// because the variables are private
		// I can not access them directly here
//		emp.name = "Betul";
//     	emp.age = 27;
		emp.salary = 100000;
		
		// if you want to set values, you need to 
		// if you want to get values, you need to 
		
		
		emp.setName("Betul");
		emp.setAge(27);
		emp.setSalary(100000);
		
		// getterlar syso icinde yazilir
		
		System.out.println(emp.getName());
		System.out.println(emp.getAge());
		System.out.println(emp.getSalary());
		
		
		
		
		
		
		
		
		
		
	}

}
