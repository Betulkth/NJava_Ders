package com.neotech.lesson20;

public class Car {

	String make, model;
	int year;
	 
	//default constructor
	
	Car(){
		System.out.println("I am the default constructor");
	}
	
	
	//second constructor with parameter
	
	Car(String mke, String mdl, int yr){
		make = mke;
		model = mdl;
		year = yr;
	}
	
	void printDetails() {
		System.out.println("I have a " + make + " " + model + " " + year);
	}
	
	
	
	
	
	
	
	
	
}
