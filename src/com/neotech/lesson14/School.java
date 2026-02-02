package com.neotech.lesson14;

public class School {

	public static void main(String[] args) {
		
		Student s1 = new Student();
		
		
		
		s1.lastName = "Karatas Taylor Hayden";
		s1.name = "Betul";
		s1.age = 27;
		s1.school = "NeoTech Academy";
		s1.studentID = 206;
		s1.grade = 'A';
		
		System.out.println(s1.name + " " + s1.lastName);
		
		s1.study();
		s1.doHomework();
		s1.grade();
		
		Student s2 = new Student();
		
		s2.lastName = "Tok";
		s2.name = "Sinem";
		s2.age = 25;
		s2.school = "Neotech Academy";
		s2.studentID = 654;
		s2.grade = 'A';
		
		System.out.println(s2.name + " " + s2.lastName);
		
		s2.study();
		s2.doHomework();
		s2.grade();
	}

}
