package com.neotech.lesson19;

public class Employee { // -> this is not mean default!

	// Access Modifiers: public, protected, default, private
	
	
	public static String company;
	public String name;
	protected String lastName;
	double salary; // default 
	private int ssn;
	
	// formula:
	//   OPTIONAL             MUST       MUST            OPTIONAL      OPTIONAL           
	// Access Modifier     dataType    variableName         =           value ;
	
	
	// METHODS with different access modifiers
	
	public void method1() {
		System.out.println("I am a public method!");
	}
	
	protected void method2() {
		System.out.println("I am a protected method!");
	}
	
	void method3() {
		System.out.println("I am a default method!");
	}
	
	private void method4() {
		System.out.println("I am a private method!");
	}
	
	
	
	
	
	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		company = "Neotech"; // static-> ayni sinifta -> direkt cagirabiliriz
		emp.name = "Tima";
		emp.lastName = "Fakoly";
		emp.salary = 150000;
		emp.ssn = 1325468;
		
		// let us try for methods
		
		emp.method1();
		emp.method2();
		emp.method3();
		emp.method4();
		
		
		
		
		
		
	}
	
	
	
	
	
}
