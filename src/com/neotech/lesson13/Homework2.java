package com.neotech.lesson13;

public class Homework2 {

	public static void main(String[] args) {
//		Write a java program to find  Maximum and minimum number in the array?

		
			int [][] numbers = {
			
			{5, 8, 36},
			{2, 7},
			{9, 12, 3}
			
			};
			
			
			int max = numbers[0][0];
			int min = numbers[0][0];
			
			for (int row = 0; row < numbers.length; row++) {
				
				for(int col =0; col < numbers[row].length; col++) {
					
					int number = numbers[row][col];
					int number2 = numbers[row][col];
					
					if(number > max) {
						max = number;
						
					} if(number2 < min) {
						 min = number2;
						 
						}
						
						
					} 
					  
				} System.out.println("The min and max numbers are: " + min+ ", " + max);
				
				
				System.out.println("---------------------------------------------------");
				
				// 2nd way
				
				int max2 = numbers[0][0];
				int min2 = numbers[0][0];
				
				for(int [] row : numbers) {
					
				for(int col : row) {
						
					if(numbers[0][0] > max) {
						numbers[0][0] = max;
					}	else if (numbers[0][0] < min) {
						numbers[0][0] = min;
					} 
				
						
					}
				
					
				} 	System.out.println("max number is: " + max + " min number is: " + min);
				
				

	}

}
