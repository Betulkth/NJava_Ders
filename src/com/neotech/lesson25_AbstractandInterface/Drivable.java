package com.neotech.lesson25_AbstractandInterface;

//this public interface Drivable {} is 100'de 100 abstract
// interface sinifindaki tum emthodlarin diger siniflarda implement edilmesi zorunlu.
public interface Drivable {

	// automatically becomes public static and final
	// boolean DRIVE_FAST -> public static and final
	
	boolean DRIVE_FAST = true;
	
	void drive();
	// drive DRIVE_FAST -> public static and final
	// for methods -> java converts them into abstract
	// you dont have to use abstract keyword 
	
	
	
	
	
	
}

interface Convertable{
	
	boolean CONVERTABLE = true;
	
	void canConvert();
		
	
	
	
	
	
	
	
}



  // yuzde 50 abstract class
abstract class Vehicles{ // -> incomplete class
	
	void start() {
		System.out.println("Vehicle can start");
	}
	
	abstract void stop ();
	
	
	
	
}

class Cars extends Vehicles implements Drivable, Convertable{

	@Override
	public void drive() {  // i have to implement this method from interface drivable
		System.out.println("Cars can drive");
		
	}

	@Override
	void stop() { // i have to implement this method from abstract class
		System.out.println("Cars can stop");
		
	}
	
	
	public void canConvert() {
		System.out.println("Car can be convertable");
	}
	
	
	
	
	
	
	
}
