package com.neotech.lesson20;

public class ConstructorTypes {

	String name;
	int age;

	// default constructor
	// no return type
	// must have the same name as the class
	// no parameters

	ConstructorTypes() {
		System.out.println("I am the default constructor!");
	}

	// we may have several constructor methods with different signatures

	// with a parameter- no return type
	ConstructorTypes(String str) {
		System.out.println("I am a constructor with a String: " + str);
	}

	ConstructorTypes(int num) {
		System.out.println("I am a constructor with an integer" + num);
	}

	ConstructorTypes(double dob) {
		System.out.println("I am a constructor with a double" + dob);

	}

	ConstructorTypes(String str, int num) {
		System.out.println("I am a constructor with 2 parameter: an integer and String" + str + " " + num);
		name = "str";
		age = num;

	}

	public static void main(String[] args) {

		// using the constructors

		ConstructorTypes ct1 = new ConstructorTypes();

		ct1.name = "Max is a dick head";
		ct1.age = 29;
		System.out.println(ct1.name + " " + ct1.age);

		System.out.println("----------------------------------");

		ConstructorTypes ct2 = new ConstructorTypes("Betul");
		System.out.println(ct2.name);

		System.out.println("----------------------------------");

		ConstructorTypes ct5 = new ConstructorTypes("Tima", 27);
		System.out.println(ct5.name);
		
		ct5.name = "Sinem";
		System.out.println(ct5.name);
		
		System.out.println(ct5.age);
		
		System.out.println("----------------------------------");


		ConstructorTypes ct3 = new ConstructorTypes("56");

		System.out.println("----------------------------------");

		ConstructorTypes ct4 = new ConstructorTypes("56.5");

		System.out.println("----------------------------------");

	}

}
