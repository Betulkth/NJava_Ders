package com.neotech.lesson25_AbstractandInterface;

public class DrivableTest {

	public static void main(String[] args) {
		
//		Drivable d1 = new Drivable();	

		// interfaceler %100 abstract oldugu icin nesne olusturamayiz
		
		
//		Drivable d1 = new Vehicles();
		
		// vehicle is also abstract
		
		
		Drivable d1 = new Cars();
		
		d1.drive();
		
		System.out.println(Drivable.DRIVE_FAST);
		
//		Drivable.DRIVE_FAST = false;
	// final is can not re-assign	
		
		
		Vehicles v1 = new Cars();
		
		v1.stop();
		v1.start();
	// v1.drive()  -> will not work
		
		
		Cars c1 = new Cars();
		
		// extends -> vehicles
		// imolement -> drivable
		// tum methodlara erisim var
		
		c1.drive();
		c1.stop();
		c1.start();
		
		
		System.out.println(c1.DRIVE_FAST);
		System.out.println(Drivable.DRIVE_FAST);
		// static method sinif ismiyle cagirlir nesne olusturmaya
		// gerek yoktur
		
		
		
		
	}

}
