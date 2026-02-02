package com.neotech.lesson21;

public class Student {
	//Write program as a Student class that has instance variables name and address. 
		//Create a constructor that will initialize those variables.
		//Print name & address of given student using displayInfo method.
	String name, address;
	
	//what is a constructor??
			//1. Its a special method which has the same name as the class
			//2. It does not have a return type, not even void
			//3. It cannot be static
			//4. We can pass parameters
			//5. We can use access modifiers to decide who gets to access a constructor
	
	
	
	//This is the same as the default constructor java uses
		//It does nothing
		Student()
		{
			
		}
	
		//this constructor takes one parameter and assigns the value 
		//to the instance variable
		Student(String name)
		{
			this.name = name;
		}
		
		
		//this constructor takes two parameters and assigns the 
		//values to the instance variables
		
		Student(String name, String address)
		{
			this.name = name;
			this.address = address;
		}
	
	
		public void displayInfo()
		{
			//using this here is not mandatory, because I only have one name variable (instance)
			//but it is a good practice to use it, since it shows that they are instance variables
			
			System.out.println("Name: " + this.name + " \nAddress: " + this.address);
		}
	
	
	
	
	
	
	
	
	
	
}
