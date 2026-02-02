package com.neotech.lesson22;

public class Car {

//  Write a Java program called Car. 
//	Specify features and behaviors of the Car class.
//  Create SportsCar and FamilyCar subclasses of the Car class with their own features and behaviors.
//  Next, create a LuxurySportsCar that will inherit the SportsCar and also will have its own features and behaviors.
//  Create objects from each class and test them.	

	String make, model;
	int year;

	Car() {
		System.out.println("I am the Car default constructor!");
	}

	Car(String make, String model, int year) {
		this.make = "make";
		this.model = "model";
		this.year = year;

	}

}

class SportsCar extends Car {  // subclasses of the Car class -> inheriting
	
	String transmission;
	int speed;
	
	SportsCar(){
		//System.out.println("I am the SportsCar default constructor!");
		
		this("AAmake", "BBmodel",2024, "Automatic", 250);    
		
	}   
	
	//how do I initialize parameters???
			//we can control/reroute the object initialization 
	
	SportsCar(String make, String model, int year, String transmission,int speed ){
		
		//I am calling the constructor of the superclass 
		//with this signature (String, String, year)
		// if I used super() --> I'd calling the default constructor of the parent class
		
		super(make, model, year); // super() ile ana siniftaki methodu cagirdik!! 
		
		//the rest of the variables belong on this class 
				this.transmission = transmission;
				this.speed = speed;
		
	}
	
	
}

class FamilyCar extends Car{
	
	boolean kidsLock;
	int seats;
	
	FamilyCar(){
		System.out.println("I am a constructor of the FamilyCar class!");
	}
	
	//if I call a parametrized constructor here, then I would be assigning default values
	
	
	public FamilyCar(String make, String model, int year, boolean kidsLock, int seats) {
		
	super(make, model, year); 
	// super() ile ana siniftaki methodu cagirdik!! 
	
	this.kidsLock = kidsLock;
	this.seats = seats;
	
	}
	
	
}


class LuxurySportsCar extends  SportsCar{
	
	
	boolean designerSeats;
	
	LuxurySportsCar(){
		System.out.println("I am a constructor of the LuxurySportsCar class!");
	}
	
	
	LuxurySportsCar(String make, String model, int year, String transmission,int speed, boolean designerSeats  ){
		
		this.designerSeats = designerSeats;
	}
	
	
	
	
	
	
}

