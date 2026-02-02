package com.neotech.lesson15;

import java.util.Scanner;

public class EmailTest {

	public static void main(String[] args) {
		
		
		GenerateEmail emailUser = new GenerateEmail();
		
		
	System.out.println(emailUser.createEmail("betul", "karatas", "gmail")); 
		
		// lets get the parameters from the user
		
		
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter your first name:");
		String firstName = input.next();
		
		System.out.println("Please enter your last name:");
		String lastName = input.next();
		
		System.out.println("Please enter your emailtype(gmail/hotmail/yahoo:");
		String emailtype = input.next();
		
		GenerateEmail emailUser2 = new GenerateEmail();
		
		System.out.println(emailUser2.createEmail(firstName, lastName, emailtype));
		
		

	}

}
