package com.neotech.lesson23;

public class Animal {

	public void eat() {
		System.out.println("All animals eat!");
	}
	
	public void sleep()
	{
		System.out.println("All animals sleep!");
	}
	
	// Compile time Polymorphism -> Method Overloading
	public void sleep(String str) {
		System.out.println(str + " is sleeping");
	}
	
	
}
class Tiger extends Animal{
	
	// overriding
	public void eat() {
		System.out.println("Tiger eats humans!");
	}
	
	// child class different method
	public void run() {
		System.out.println("Tiger runs very fast");
	}
	
	
	
	
	
	
}