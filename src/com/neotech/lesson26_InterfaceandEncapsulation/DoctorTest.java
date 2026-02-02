package com.neotech.lesson26_InterfaceandEncapsulation;

public class DoctorTest {

	public static void main(String[] args) {
		
		
		Doctor doc = new Doctor();
		
		doc.SetEmail("doctor@hotmail.com");
		doc.setLicenceID(654654L);
		doc.setPhoneNumber(5054789632L);
		
		System.out.println(doc.getEmail());
		System.out.println(doc.getLicenceID());
		System.out.println(doc.getPhoneNumber());
		
		
	}

}
