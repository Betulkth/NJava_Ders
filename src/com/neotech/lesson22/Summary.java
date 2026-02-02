package com.neotech.lesson22;

public class Summary {
/*
 * What is inheritance in Java?
	- the process when a child/sub/derived class inherits all features and behaviors form a parent/super/base class
	
	Why is inheritance important?
	- eliminates code redundancy
	- improves code re-usability

	How do we implement it?
	- using the EXTENDS keyword

	What types of inheritance are there?
	- single     -----> 1 parent extended by 1 child
	- hierarchical ---> 1 parent extended by multiple children
	- multilevel  ----> grandparent - parent - child
	- multiple inheritance --> not supported in Java, but can be achieved through interfaces

--------------------------------
	Who is the parent of all Java classes??
	- Java OBJECT class

	Be careful:
	1. private members are not inherited 
	2. default member of a super class is not reachable from a subclass in a different package
	3. protected makes a member available also when extended from another package

	Is constructor inherited??
	NO!

	THIS keyword: - used to access current object members (variables and methods)
	this() - used to call a constructor of the current class   // can call different constructors, not just default -- this(name, lastName)

	SUPER keyword - used to access immediate parent class members (variables and methods)
	super() - used to specify which parent constructor to call. Depending on the parameters, Java calls the respective constructor -- super(name, lastName)

	When we do not use super() inside the child class, Java itself makes a call to the default constructor of the super class (super());
	Instead, we use super() when we want Java to execute a parametrized constructor of the parent class.

--------------------------------
Method overloading: A Java feature that allows to have multiple methods with the same name within the same class.

How can we achieve it?
	1. Having different number of parameter
	2. Having different types of parameter
	3. Having different order
	*** Changing the return type does not differentiate the methods!

What can we overload?
	- methods()
	- constructors()
 */
}
