package com.neotech.lesson26_InterfaceandEncapsulation;

public class Doctor {

	private long licenceID;
	private long phoneNumber;
	private String email;
	
	
	/* Getter
	 * -> will have a return type same as the type 
	 * of the variable we are returning
	 */
	
	public long getLicenceID() {
		return licenceID;
	}
	
	
	public long getPhoneNumber() {
		return phoneNumber;
	}
	
	public String getEmail() {
		return email;
	}
	
	
	/* Setter
	 * -> will have void return type 
	 * -> input parameter
	 * -> perform assignment
	 */
	
	public void setLicenceID(long licenceID) {
		this.licenceID = licenceID;
	}
	
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber =  phoneNumber;
	}
	
	//setter for Email: I will assume that I have to consider these requirements: 
			//1. email cannot be empty
			//2. email must contain @gmail
	public void SetEmail(String email) {
		
		
		if(!email.isEmpty()) {
			if(email.contains("@gmail")) {
				this.email = email;
			} else {
				System.out.println("You ave to use a gmail account!!");
			}
		} else {
			System.out.println("Email can not be empty!");
		}
	}
	
	//we could do this. Ancak boyle tek satir kod yazdigimiz zaman
	// ayri ayri cond belirtemeyiz
	
		//	if (!email.isEmpty() && email.contains("@gmail"))
		//	{
		//		this.email = email;
		//	}
	
	
			
	
}
