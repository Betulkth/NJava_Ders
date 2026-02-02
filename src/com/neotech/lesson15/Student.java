package com.neotech.lesson15;

import java.util.Scanner;

//Create a class Student that will have a method getGrade.
//Your method should accept the score of a student and return a grade:
//	score > 90 - A
//	score > 80 - B
//	score > 70 - C
//	score > 50 - D
//	anything else - F

public class Student {
	
	// 1. Adim istenilen methodu olusturma: 
	// Comparing yaptigimiz icin burada switch kullanamayiz

	int getGrade(int score) {

		if (score > 90 && score < 100) {                 // 2. adim kosullari listeleme
			System.out.println("Your grade is: 'A'");
		} else if (score > 80) {
			System.out.println("Your grade is: 'B'");
		} else if (score > 70) {
			System.out.println("Your grade is: 'C'");
		} else if (score > 50) {
			System.out.println("Your grade is: 'D'");
		} else if (score > 0 && score < 50) {
			System.out.println("Your grade is: 'F'");
		}

		return score;
		
				
			
			
			
		}

	

	public static void main(String[] args) {

		Student betul = new Student();      // 3. adim: siniftan nesne olusturma

		Scanner input = new Scanner(System.in);            // 4. adim: user input olusturma 
		System.out.println("Please enter your grade: ");
		int grade = input.nextInt();

		betul.getGrade(grade);       // 5. adim: nesne ile birlikte methodu kullanma

	}

}
