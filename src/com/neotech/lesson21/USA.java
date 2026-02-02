package com.neotech.lesson21;

public class USA {

	// INSTANCE VARIABLES
	String state, stateCapital;
	
	
	// constructor
	
	public USA(String state, String stateCapital) {
		this.state = state;
		this.stateCapital = stateCapital;
	}
	
	// lets create some methods
	
	public void displayState() {
		System.out.println(state);
	}
	
	public void displayCapital() {
		System.out.println(stateCapital);
	}
	
	
	public void displayInfo() {
		
		this.displayState(); 
		// we're calling a method, inside another method to display the state
		// we do not have to use this keyword in here, compiler already know
		//we don't have to use 'this', compiler will already know what we're referring to
		
		displayCapital(); 
	}
	
	
	
	
	public static void main(String[] args) {
		
		USA us1 = new USA("NY", "Albany");
		
		us1.displayState();
	//	us1.displayState();
		
	//	us1.displayCapital();
		
		us1.displayInfo();
		

		
		
		
	}

}
