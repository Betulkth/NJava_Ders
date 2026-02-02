package com.neotech.lesson20;

public class Message {

	
	Message(){
		System.out.println("default constructor");
	}
	
	Message(String str){
		this();  // -> calling the default constructor bc there is no parameters 
		System.out.println("Constructor with message:" + str);
	}
	
	//This
	/*Used with variables and methods
	 * One of the uses is differentiate between local and instance variables in a method call
	 * 
	 */
	
	//This()
	/*Used with constructors only
	 * Used to call one constructor from another belonging to the same class
	 * 
	 */
	
	
	public static void main(String[] args) {
		
		Message obj = new Message();
		
		Message obj2 = new Message("hello");
	}
	
	
	
	
	
	
	
	
	
}
