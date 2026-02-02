package com.neotech.lesson14;

public class Technologies {

	public static void main(String[] args) {
		
		
		
		Phone Phone1 = new Phone();
		Phone1.brand = "Apple";
		Phone1.operatingSystem = "IOS";
		Phone1.screen = "Touch";
		Phone1.gb = 256;

		System.out.println("The properties of Phone1 -> " + "Brand: " + Phone1.brand + ", " + "Operating System: "
				+ Phone1.operatingSystem + ", " + "Screen: " + Phone1.screen + ", " + "Memory: " + Phone1.gb);
		
	    Phone1.ring();
		Phone1.talk();
		Phone1.takePicture();
		
		System.out.println();

		Phone Phone2 = new Phone();
		Phone2.brand = "Samsung";
		Phone2.operatingSystem = "Microsoft";
		Phone2.screen = "Touch";
		Phone2.gb = 128;

		System.out.println("The properties of Phone2 -> " + "Brand: " + Phone2.brand + ", " + "Operating System: "
				+ Phone2.operatingSystem + ", " + "Screen: " + Phone2.screen + ", " + "Memory: " + Phone2.gb);
		
		Phone2.ring();
		Phone2.talk();
		Phone2.takePicture();
		
		System.out.println();

		Phone Phone3 = new Phone();
		Phone3.brand = "Nokia";
		Phone2.operatingSystem = "Android";
		Phone2.screen = "No Touch";
		Phone2.gb = 64;

		System.out.println("The properties of Phone3 -> " + "Brand: " + Phone3.brand + ", " + "Operating System: "
				+ Phone3.operatingSystem + ", " + "Screen: " + Phone3.screen + ", " + "Memory: " + Phone3.gb);
		
        Phone3.ring();
		Phone3.talk();
		Phone3.takePicture();

	}

}
