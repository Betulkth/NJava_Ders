package com.neotech.lesson13;

public class Homework {

	public static void main(String[] args) {
		
//		Homework 1:
//			Create an array of countries: north America countries, south America countries, Europe countries, Asian countries, African countries. 
		//  Then print all values from that array using 2 different loops 
		//  and calculate how many total countries been stored.

		
		String [][] countries = {
				
				{"Canada", "Costa Rica", "Guatemala"},
				{"Brazil", "Argentina", "Peru"},
				{"France", "Greece", "Turkiye"},
				{"Russia", "India", "Japan"},
				{"Libya", "Ethiopia"}
				
				};
		
		int total = 0;
		
		for (int row =0; row < countries.length; row++) {
			
			for (int col =0; col <countries[row].length; col++) {
				
				System.out.print(countries[row] [col] + ", ");
				total ++;
			}
			
			System.out.println();
		} 
		System.out.println("The total of the countries: " + total);
		
		System.out.println("---------------------------------------");
		
		// 2nd way
		
		int sum = 0;
		
		for (String [] row : countries) {
			
			for(String col : row) {
				
				System.out.print(col + " ");
				sum ++;
			}
			
		} System.out.println("The total is: " + sum);
		
			

		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
