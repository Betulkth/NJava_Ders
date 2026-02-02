package com.neotech.lesson21;

public class Animal {

	// some attributes
	
	String name, color;
	int age, weigth;
	
	// lets create some behaviors(methods)
	
	public void eat() {
		System.out.println("All animals eat!");
	}
	
	
	public void sleep() {
		System.out.println("All animals sleep!");
	}
	
	public void displayInfo() {
		System.out.println("Name: " + name + "\n Color: " + color 
				+"\nAge: "+ age + "\nWeight: " + weigth);
	}
	
	
	
	
	
}
