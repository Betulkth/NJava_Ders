package com.neotech.lesson15;

import java.util.Scanner;

public class GenerateEmail {

	/*
	 * Create a method createEmail(). Based on provided users firstName, lastName
	 * and emailType, your method should return complete email address. Example:
	 * firstName -> john lastName -> snow emailType -> gmail return ->
	 * johnsnow@gmail.com
	 */

	// String firstName, lastName, emailType;

	public String createEmail(String firstName, String lastName, String emailType) {

		String create = firstName + lastName + "@" + emailType + ".com";
		return create;

	}

	public static void main(String[] args) {
		
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter first name:");
		String firstName = input.next();
		
		System.out.println("Please enter last name:");
		String lastName = input.next();
		
		System.out.println("Please enter emailType: gmail/hotmail/yahoo");
		String emailType = input.next();
		
		
		

		GenerateEmail obj1 = new GenerateEmail();

		System.out.println(obj1.createEmail(firstName, lastName, emailType));

	}

}
