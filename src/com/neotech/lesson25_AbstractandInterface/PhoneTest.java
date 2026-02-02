package com.neotech.lesson25_AbstractandInterface;

public class PhoneTest {

	public static void main(String[] args) {
		
//		Phone ph1 = new Phone();
		// abstract mean is the thing is not finished
		// so we can not make an object from abstract parent class
		// we can not instantiate the Phone class since it is abstract (not finished,
		// not fully implemented)
		
		Phone iphone = new Iphone();
		// phone sinifi ozelliklerine sahip bi IPHONE NESNESI olsuturuyoruz
		// upcasting
		
		iphone.call(); // -> overriding from parent class - child method will run
		iphone.text(); // -> inheriting, coming from parent class - parent method will run
		
		iphone.takePicture(); // -> implementing, from parent class // Abstract method - child method will run
		iphone.playMusic(); // -> implementing, from parent class // Abstract method
		// looks like overriding but method body did not defined in the parent class
		// so it is different
		
		Phone samsung = new Samsung();
		
		samsung.call(); // -> inheriting, coming from parent class
		samsung.text(); // -> inheriting, coming from parent class
		
		samsung.takePicture(); // -> implementing, from parent class
		samsung.playMusic(); // -> implementing, from parent class
		
//		samsung.googlePlay();  -> parent sinifi bu child methoda erisemez(Phone)
		
		System.out.println("-----------------------------------------");
		
		Phone[] brands = {new Iphone(), new Samsung()} ;
		
		for(Phone el : brands) {
			el.call();
			el.text();
			el.takePicture();
			el.playMusic();
		//	el.googlePlay(); bu yalnizca samsung sinifina ait bir method
		
		}
		
		

	}

}
