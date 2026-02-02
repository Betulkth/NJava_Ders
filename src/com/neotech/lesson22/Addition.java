package com.neotech.lesson22;

public class Addition {

	/* Method Overloading
	 * Creating multiple methods with the same name but different signature
	 * - By changing the NUMBER OF THE PARAMETERS
	 * - By changing the TYPE OF THE PARAMETERS
	 * - By changing the order
	 */ 
	
	
	
	// method signature: void add(int, int)
	void add (int a, int b) {
		System.out.println(a+b);
	}
	
	
	// method signature: void add(int, int, int)  
	//-> method overloading by changing the number of parameters
	void add(int a, int b, int c) {
		System.out.println(a+b+c);
	}
	
	
	// void add(int, int)  ----> not method overloading because it has the same signature as above
	
//	void add(int c, int d) {
//		System.out.println(c+d);
//	}
	
	
	// void add(double, double)-> method overloading by changing the parameter types
	void add(double a, double b) {
		System.out.println(a+b);
	}
	
	
	void add(double a, double b, double c) { //  -> method overloading
		System.out.println(a+b+c);
	}
	
	
	// void add(double, int) 
	//-> method overloading
	void add(double d, int i) {
		System.out.println(d+i);
	}
	
	// void add(int, double) -> method overloading
	void add(int i, double d) {
		System.out.println(i+d);
	}
	
	// -> method overloading
	void add(String str, int i) {
		System.out.println("Can not add them!!!");
	}
	
	
	// -> method overloading
		void add(int i, String str) {
			System.out.println("Still can not add them!!!");
		}
	
	
	
	
	
	
	


}
