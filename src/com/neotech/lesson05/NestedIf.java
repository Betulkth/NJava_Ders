package com.neotech.lesson05;

public class NestedIf {
public static void main(String[] args) {
	
	boolean isMorning = false;
	boolean isSchoolDay = true;
	boolean isweekend = true;
	
	
	if(isMorning) {
	
	System.out.println("Good morning");
	
	    if(isSchoolDay) {
	
		System.out.println("You are at school!");
	
		  } else {
	
			   System.out.println("You are at home");
	   } 
	} else {
	
    System.out.println("Good afternoon");
    
    if(isweekend) {
    	System.out.println("You are at the movies!");
    } else {
    	System.out.println("You are sleeping");
    }
        }
	
	/*
	 * Create a java program to check if it is Friday or not. If it is Friday, print
	 * "It's Friday!!! I am going to watch a movie!" If the date is 13, then print
	 * "I will watch a scary movie" If the date is not 13, then print "I will watch
	 * a Comedy" If it is not Friday, then print
	 * "It is NOT Friday, so I will study JAVA!"
	 */
	
	//what if the task had also this requirement:
	//if the date is 15 I will watch a thriller.

    //now we will have a nested else if structure
	
	Boolean isFriday = true;
	int theDate = 15;
	
	if(isFriday) {
		
		System.out.println("It's Friday!!! I am going to watch a movie! ");
		
		 if(theDate == 13) {
			 
			System.out.println("I will watch a scary movie ");
		} else if (theDate == 15 ){
			System.out.println("I will watch a thriller movie!");
			
		}else {
			
			System.out.println("I will watch a comedy");
		}
	} else {
		
		System.out.println("It's NOT a Friday so I will study Java :(");
	}
	
	
	
	
	
	
	
}
}
