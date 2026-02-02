package com.neotech.lesson05;

public class NestedElseIf {
	public static void main(String[] args) {
		
		
		//Write a Java Program to check if the student has completed the quiz. 
				//if the student did the quiz, then check the score and give these evaluations:     s<=90
				//if the score is 90 or above 90, then print "A, Great Job"                         s 80-90
				//if the score is 80 to 90[, then print "B, Well Done!"                              s 70-80
				//if the score is 70 to 80[, then print "C, You Passed!"
				//Otherwise, print "Try harder next time".
		
		boolean quizIsDone = true;
		int scoreIs = 85;
		
		
		if(quizIsDone) {
			
			if (scoreIs >= 90) {
				System.out.println("A, great job!");
				
			} else if (scoreIs >= 80) {
				System.out.println("B, Well done!");
					
				} else if(scoreIs>= 70) {
			System.out.println("C, you passed!");
				
		    } else {
			System.out.println("Try harder next time");
		}  
			
	        }else {
			System.out.println("You did not the quiz, you failed.");
		}
	
		
		
		
		
		
		
		
		
	}

}
