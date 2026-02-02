package com.neotech.lesson13;

public class Task3 {

	public static void main(String[] args) {
		int numbers[][] = {

				{ 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };
		
		int sum = 0;
		
		for(int row = 0; row < numbers.length; row++) {
			
			for(int col = 0; col < numbers[row].length; col ++) {
				
				sum += numbers[row][col];
			}
			
			System.out.println("The total is: " + sum);
		}
		
		System.out.println("----------------------------------");
		
		// 2nd way
		 int sum2 = 0;
		
		for(int [] row : numbers) {
			
			for(int col : row) {
				
				System.out.println(col + " ");
				sum2 += col;
				
			}
			
		} System.out.println("The total is: " + sum2);
		
		
		

	}

}
