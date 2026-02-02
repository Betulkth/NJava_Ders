package com.neotech.lesson13;

public class Task2 {

	public static void main(String[] args) {
		
		
int numbers [][] = {
				
				{1, 2, 3, 4},
				{5, 6, 7, 8},
				{9, 10, 11, 12}
		};


for(int row = 0; row < numbers.length; row++) {
	
	for(int col = 0; col < numbers[row].length; col++) { // every row might have different length
		
		if(numbers[row][col] % 2 == 0) {
			
			System.out.print(numbers[row][col] + " ");
		}
		
	}
	
	System.out.println();
}

for(int [] row : numbers ) {
	
	for(int col : row) {
		
		if(col % 2 == 0) {
			System.out.println(col + " ");
		}
		
	}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
