package com.neotech.lesson21;

public class Dog extends Animal {
// by using extend, we get all attributes and behaviors 
	// of the animal class

	// dog specific attribute

	String breed;

	// dog specific behaviors

	public void bark() {
		System.out.println("Only dogs barks");
		System.out.println("The breed is: " + breed);
		System.out.println("The name is " + name);
	}

	

}
