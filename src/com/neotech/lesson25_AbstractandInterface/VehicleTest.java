package com.neotech.lesson25_AbstractandInterface;

public class VehicleTest {

	public static void main(String[] args) {

		/*
		 * Vehicle --> abstract sinif - no nesne 
		 * Car --> abstract sinif - no nesne
		 * Vehicle v = new Car --> abstract sinif no nesne
		 */

		// Vehicle v = new Vehicle("Red");
		// Car c = new Car("Black", "Honda");
		// ikisi de abstract sinifi oldugu icin nesne olusturamayiz

		Vehicle v1 = new Tesla("Red", "ZX");
		// Vehicle -> Tesla upcasting (grandparent)

		v1.brake();
		v1.drive();
		v1.stop();
		v1.start();
		
	
		Car c1 = new Tesla("White", "ZX");
		// Car -> Tesla upcasting (parent)
		
		c1.drive();
		c1.stop();
		c1.start();
		c1.brake();
		c1.carDetails();
		
		// down-casting the object from Vehicle to Tesla
		Tesla t1 = (Tesla) v1;
		t1.display();
		
		Tesla t2 = new Tesla("Black", "ZX");
		// Tesla -> Tesla normal nesne
		
		t2.brake();
		t2.carDetails();
		t2.display();
		
		t2.drive();
		t2.stop();
		t2.start();
		t2.brake();
		
			
		Vehicle v2 = new Toyota("Red", "4runner");
		// Vehicle -> Toyota upcasting (grandparent)
		
		v2.drive();
		v2.stop();
		v2.start();
		v2.brake();
		
		Car c2 = new Toyota("Black", "4runner");
		// Car -> Toyota upcasting (parent)
		c2.drive();
		c2.stop();
		c2.start();
		c2.brake();
		
		c2.carDetails();
		
		Toyota t3 = new Toyota("White", "4runner");
		
		t3.drive();
		t3.stop();
		t3.start();
		t3.brake();
		
		t3.carDetails();
		
		System.out.println("----------------------------------");
		
		
		
		Vehicle[] cars = {v2, c2, t3, t2, c1, v1};
		
		for(Vehicle el : cars) {
			
			el.drive();
			el.stop();
			el.start();
			el.brake();
			
		
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
