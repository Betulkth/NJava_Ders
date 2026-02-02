package com.neotech.lesson19;

public class StaticKeyword {

	/* Class: blueprint -> StaticKeyword                        -> Obj1  -red(Iphone)
	 *                                                           -> Obj2  -blue(Iphone)
	 *                                                            -> Obj3  -white(Iphone)
	 *    -brand(s)  -> iphone 
	 *    -color
	 * 
	 */
	
	
	// we will use an instance variable if; 
	// everytime that I create an object that variable can have a different value 
	String color;
	int memory;
	

	// why would I create an instance object everytime if it a certain properties of an object --> static 
	static String brand;
	static boolean touchscreen;
	
	
	// 1. instance method: in the instance method I can use static and non static variable
	void displaySpecifiInfo() {
	System.out.println("We build a " + brand + " with " + memory + "GB memory and it is " 
	+ color);
	}
	
	
	// 2. Static method: static methods can run directly using the className. So, they can 
	//not reference the instance variables. So, we can only use static variable.
	
	static void displaySpecificInfo_2() {
	//	System.out.println("We build a " + brand + " with " + memory + "GB memory and it is " 
	//			+ color);
		
		
		System.out.println("Brand is " + brand + " and the touchscreen is " + touchscreen); 
	}
	
	
	
	
	
	public static void main(String[] args) {

		
		// I can access any static member of a class without creating an object
		// that is why, it can not contain any non-static members
		
		// StaticKeyword.displaySpecificInfo_2();
		
		//I can also call it without the className in front (because I am calling it within the same class)
		displaySpecificInfo_2();
		
		// am I changing the value of touchscreen?
		// NO. I am creating a local variable
		
		boolean touchscreen = true;
		
		// what about now, which one is changing?
		//still LOCAL
		touchscreen = false;
		
		
		// so how can I change the static variable?
		//I will have to specify to static variable using the classname
		StaticKeyword.touchscreen = true;
		
		
		
		//I will not need to specify using className if I do not have a local variable
		//with the same name
		brand = "Iphone";
		
		
		// will this print change?
		//YES, we have assigned a value to brand and touchscreen
		displaySpecificInfo_2();

		
		//can I call displaySpecificInfo() ??
		//NO, we cannot not. We need to create an object to deal with non-sataic members
		
		
		StaticKeyword iphone1 = new StaticKeyword();
		
		iphone1.memory = 64;
		iphone1.color = "red";
		
		//now I can call the instance methods -> YES
		iphone1.displaySpecifiInfo();
		
		// can I still call the static method? -> YES
		displaySpecificInfo_2();
		
		
		// can I call it using a specific object? 
		//-> Yes, we can but it is not the proper way
		
		iphone1.displaySpecificInfo_2();
		
		// what is the PROPER way?
		StaticKeyword.displaySpecificInfo_2();
		
		
		
		
		
	}

}
