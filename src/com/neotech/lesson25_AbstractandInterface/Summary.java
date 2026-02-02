package com.neotech.lesson25_AbstractandInterface;

public class Summary {

	/*
	 * Main OOPC in Java

1. Inheritance - When child class inherits all properties and behavior from the parent 
	4 types of inheritance: single, hierarchical, multilevel,(a->b->c->d),   multiple->interface-> (that's how we do multiple inheritance)

2. Polymorphism - The process when methods/objects can perform different actions
	1. runtime/dynamic/late binding ----> method overriding (requires inheritance)
	2. compile/static/early binding ----> method overloading (within the class)

3. Abstraction - The process of hiding the implementation details and showing only functionality to the user. 
	1. Abstract class: A class that has abstract keyword and includes unimplemented/abstract methods
	2. Interface: A file that has only abstract methods and static final variables

ABSTRACT: Is a non access modifier that identifies class/method as INCOMPLETE

Abstract class: 
	* Can have abstract and non abstract methods
	* Can have constructors
	* Can have instance and static variables
	* Can have static methods

	***WE CANNOT CREATE AN OBJECT OF AN ABSTRACT CLASS***

Abstract class vs Interface:
1. AC can have instance variables but interfaces cannot
2. AC can have constructors but interfaces cannot
3. AC can have implemented methods but interfaces cannot 
4. In java, we can extend only ONE class but we can implement MULTIPLE interfaces (that's how we do multiple inheritance)
5. In AC we can use any access modifier for variables and methods while in interfaces all variables are public static final and all methods are public abstract

NOTE: Since Java 8, interfaces can have static and default methods
	 */
}
