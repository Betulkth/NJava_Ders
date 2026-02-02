package com.neotech.lesson21;

public class School {

	public static void main(String[] args) {

		// creating an object using the default constructor
		Student st1 = new Student();

		st1.displayInfo();

		st1.name = "Max";
		st1.address = "Turkiye";

		st1.displayInfo();

		System.out.println("--------------------");

		Student st2 = new Student("Betul");

		st2.displayInfo();

		st2.address = "CT";

		st2.displayInfo();
		

		//how does Java tell which constructor you are using??
		//Based on the constructor signature
		
		//Student(String, String)
				Student st3 = new Student("Umut", "NY");
				
				st3.displayInfo(); //what does this print?

	}

}
