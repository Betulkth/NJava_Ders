package com.neotech.lesson20;

public class ThisKeyword { 
	
	
	int a,b;
	
	ThisKeyword(){
		
	}
	
	// This keyword using for instance variables
	/*I want to assign the values of my instance variables
	 * using the constructors parameters
	 * but they both share the same name, so I have to differentiate them from each other
	 * this keyword makes sure it points to the instance variable
	 * 
	 */
	ThisKeyword(int a, int b){
		// points to the instance variables
		this.a=a;
		this.b=b;
	}
	
	void sum (int a, int b) { // local variables -> [a,b]
		
		System.out.println("Sum of instance variables: " + (this.a + this.b));
		System.out.println("Sum of local variables: " + (a+b));
		
	}
	
	
	

}
