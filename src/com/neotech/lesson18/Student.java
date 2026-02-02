package com.neotech.lesson18;

//Create a Class called Student 
//▪ Create three variables studentName, studentID and numberOfStudents (should be a static variable)
//▪ Create three objects of the Students Class
//▪ Set the value for studentName, studentID and increment
//the numberOfStudents for each object
//▪ Print out total the number of students
public class Student {

	
	String studentName;
	int studentID;
	static int numberOfStudents;
	
	void printInfo () {
		System.out.println("Student name: " + studentName + ", " + "Student ID: " + studentID 
				+ ", " + "number of student: " + numberOfStudents);
	}
	
	
	
	
	public static void main(String[] args) {
		
		Student s1 = new Student();
		Student s2 = new Student();
		
		
		s1.studentName = "Betul";
		s1.studentID = 13;
		s1.numberOfStudents = 1;
		s1.numberOfStudents++;
		
		
		s2.studentName = "Sinem";
		s2.studentID = 45;
		s2.numberOfStudents = 2; // static methoda atadigimiz son deger hepsi icin gecerli
		s1.numberOfStudents++;
		
		s1.printInfo(); // static methoda atadigimiz son deger hepsi icin gecerli
		s2.printInfo(); // static methoda atadigimiz son deger hepsi icin gecerli
		
		System.out.println(numberOfStudents);
		
		
		
		

	}

}
