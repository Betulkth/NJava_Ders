package com.neotech.lesson24;


/* Acces modifierdan sonra yazilir -> public final, protected final...
 * Bir class final keyword ile olusturulursa subclass, inherit edilemez
 * Bir variable final ile olusturulursa re-assign edilemez
 * Final ile olusturulan method Overloading edilebilir ancak OVERRIDING EDILEMEZ
 * 
 */



// if we make this class FINAL it means it can not be extended
// from anyone

// public final class FinalKeyword {

public class FinalKeyword {

	public static String str = "Hello";
	
	// this is a final variable
	public static final String str1 = "Bye";
	
	
	public static void main(String[] args) {
		
		str = "Hi";  // i am re-assigning a value
		
//		str1 = "Good bye"; // compiler error
		
	// local variable
		
		final String finalStr = "Java is so much fun - Tima";
		
		// can I change finalStr --> no I can not
//		finalStr = "Eclipse is fun"; // compiler error
		
		
		
		
	}
	
	
	//lets create a final method:
	
	public final void hello() {
		System.out.println("Hello from final method!");
	}
	
	// can I overload a final method
	// overloading --> in same class using same method name
	// so YES we can
	
	public final void hello(String str) {
		System.out.println("Hello " + str);
	}
	
	
	
	
	
	
}


class SubClass extends FinalKeyword{
	
	// lets try overriding the hello() method
	// we can not override final method
	
//	public final void hello() {
//		System.out.println("Try to overrride a final method, but we can not ");
//	}
	
	
	// we careste just another method - different
	public void hello(int num) {
		System.out.println();
	}
	
	
	
	
}