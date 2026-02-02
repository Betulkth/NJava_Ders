package com.neotech.lesson20;

public class ConstructorIntro {

	// Constructors are used to write the logic that is executed 
	//during object creation. Used to Set the instance variables
	// Method also used to write the logic that is executed when we call the method
	
	
	
	
	
	
	//some features
	String name;
	int age;
	
	
	
	// declaring a constructor:
	// name of constructor has to be same with the name of the class
	//there is no return type for constructor
	
	ConstructorIntro(){
	System.out.println("I am the default constructor!");	
	}
	
	
	
	public static void main(String[] args) {
		
		ConstructorIntro con = new ConstructorIntro();
		
		System.out.println(con.name);
		
		ConstructorIntro con2 = new ConstructorIntro();
		
		con.name = "Betul";
		con.age = 26;
		
	System.out.println(con.name + " " + con.age);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
