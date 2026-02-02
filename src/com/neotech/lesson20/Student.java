package com.neotech.lesson20;

public class Student {

	// write a java program of Class Student that takes students name and 3 subject
	// grades
	// Inside your class also have a method to calculate Average Grade ->
	// functionality
	// Test student class for 5 different students with different marks -> make an 5
	// objects
	// Your program should print an average mark of each students name ->
	// constructor?

	// instance variables:
	String name;
	int grade1, grade2, grade3;

	// constructor:
	Student(String nme, int g1, int g2, int g3) {

		name = nme;
		grade1 = g1;
		grade2 = g2;
		grade3 = g3;

	}

	int AverageGrade() {

		int totalGrades = grade1 + grade2 + grade3;
		int average = totalGrades / 3;
		return average; // (grade1+grade2+grade3)/3
	}
	
	void Print() {
		System.out.println(name + " has average " + AverageGrade());
	}

	public static void main(String[] args) {

		Student s1 = new Student("Betul ", 85, 95, 90);
		System.out.println(s1.name + " has average " + s1.AverageGrade());
		
		Student s2 = new Student("Emrah ", 85, 95, 100);
		System.out.println(s2.name + " has average " + s2.AverageGrade());	
		
		Student s3 = new Student("Sinem ", 100, 100, 95);
		System.out.println(s3.name + " has average " + s3.AverageGrade());		
		
		Student st4 = new Student("Max", 100, 90, 100);
st4.Print();
	}

}
