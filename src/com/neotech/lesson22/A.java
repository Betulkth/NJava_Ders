package com.neotech.lesson22;

public class A {
	
//	Homework 1:
//	    Write program for multilevel inheritance where class A is inherited by B and class B is inherited by class by C.

	
	String name = "A";
	String lastName = "Test";
	
	void method (){
		System.out.println("This is a method in class A!");
		System.out.println(this.name);
	}

}


class B extends A {  // -> we can not put access modifier in front of classes
	
	String name = "B";
	
	void method() {
		System.out.println("This is a method in class B!");
		System.out.println(name);  // same as this.name
		System.out.println(super.name); 
		super.method();  // -> class A' daki 'A' yi cagiriyoruz
	}
}	
	
class C extends B {
		
		String name = "C";
		
		void method () {
			System.out.println("This is a method in class C!");
			System.out.println(this.name); // C yi isaret ediyor
			System.out.println(super.name); // B yi isaret ediyor
			super.method(); // parent(b)deki methodu isaret ediyor
			System.out.println(lastName);
		}
		
		
	}
	
	
	
