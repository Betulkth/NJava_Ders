package com.neotech.lesson26_InterfaceandEncapsulation;

public class Summary {

	/*
	 * Fundamental Object Oriented Programming Concepts
1. Inheritance
2. Polymorphism
3. Abstraction
	The process of hiding the implementation details and showing only functionality to the user.
	It can be achieved through Abstract classes AND Interfaces
4. Encapsulation

Encapsulation: is a mechanism of wrapping the variables and coding them in methods so that they can only be accessed through these methods from outside the class. 

Encapsulation ==== Data hiding

How to do it:
	1. Make variables private
	2. Make public getters and/or setters to access the private variables


Class Summary: 

Class --> is a template/blueprint 
            - can have features 		(variables)
            - can have behaviors		(methods)


Object --> an instance of a class


Inheritance --> when a child class would inherit all the features and behaviors from a parent
                4 types: 
                    - single 
                    - hierarchical
                    - multilevel
                    - multiple 

Polymorphism --> the same object taking different shapes
        1. method overloading
            -- static/early/compile 	- same method name, different number/type/order of parameters within the same class
        2. method overriding
            -- dynamic/late/runtime     - requires inheritance, exact same method in parent and child classes

Abstraction	 --> the process of hiding implementation details
        1. Abstract classes (partial abstraction)
        2. Interfaces		(full abstraction) 

        ** to differentiate easy between Interfaces and abstract classes:
                -- every variable in an interface must be public static final
                        -- this means not instance variables
                            -- this means no constructor
                                -- this means we cannot create an object of it
                -- every method must be abstract

Encapsulation	-- data hiding  -- we are wrapping the variables (making them private) and coding methods to allow the users to 
                                    work with them

                how do we do it: 
                    make the variables private
                    implement public getters and setters

Access Modifier
    -- visibility

    public 	-- seen anywhere in the project
    private -- seen only within the class 

    default -- when we do not put explicitly an access modifier -- within package

    protected -- if there is not inheratance involved, protected is exactly same as the default
              -- if there is inheratance then we can access the protected members from outside the package 
	 */
}
