package com.neotech.lesson21;

public class Constructors {

	// constructor chain:
	
	//1 -> default
	Constructors(){
		this(5);
		System.out.println("default Constructor ");
	}
	
	
	
	
	
	// 2
	Constructors(int x){
		this(5,10);
		System.out.println("Hello form 2nd Constructor ");
	}
	
	
	
	
	//3
	Constructors(int x, int y){
		System.out.println("Hello form 3rd Constructor ");
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		
		
		Constructors cs1 = new Constructors();
		
		
		Constructors cs2 = new Constructors(5);
		
		
		
		
		
		
		

	}

}
