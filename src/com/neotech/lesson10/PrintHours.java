package com.neotech.lesson10;

public class PrintHours {

	public static void main(String[] args) {
		// print the whole combination of hours in a digital clock
		
		
		for(int hour = 0; hour < 24; hour++) {
			
			//System.out.println(hour + " ");
			
			for(int min = 0; min < 60; min++) {
				
				//System.out.println(hour + ":" + min );
				
				// I want to make sure that when I have a single digit, I add a zero in front of it
			    // When hour less than 10 and min less than 10 -> 01:01
				
				 if (hour < 10 && min < 10) {
					 
					 System.out.println("0" +hour + ":0" + min);
					 
				 } else if (hour < 10 && min >= 10 ){ // when hour < 10 and min >= 10
					 
					 System.out.println("0" +hour + ":" + min);
					 
				 } else if (hour >= 10 && min < 10) {
					 
					 System.out.println(hour + ":0" + min);
					 
				 } else {
					 
					 System.out.println(hour + ":" + min);
				 }
				 
				 
				 
			
			}
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
