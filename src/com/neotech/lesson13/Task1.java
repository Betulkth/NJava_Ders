package com.neotech.lesson13;

public class Task1 {

	public static void main(String[] args) {
		
		// create a 2D array of integer type with 3 rows and 4 columns and print all of them
		
		int numbers [][] = {
				
				{1, 2, 3, 4},
				{5, 6, 7, 8},
				{9, 10, 11, 12}
		};
		
		//Do I need a nested for to print just the first column?
		
				//our 2D array: numbers
				for (int row = 0; row < numbers.length; row++)
				{
					for (int col = 0; col < numbers[row].length; col++)
					{
						System.out.print(numbers[row][col] + " ");
					}
					System.out.println();
				}
				
				//for each loop
				//numbers is a 2D array
				
//				{
//		  			{		},
//		  			{		},
//		  			{		},
//					{		},
//				}
		
		for(int row= 0; row < numbers.length; row++) {
			
			for(int col = 0; col < numbers[row].length; col++) {
				
				System.out.print(numbers[row][col] + " ");
			}
			
			System.out.println();
		}
		
		// second way
		
		for(int [] row : numbers) {
			
			for(int col : row) {
				
				System.out.println(col + " ");
			}
			System.out.println();
		}
		
		
		
		
		
		
		

	}

}
