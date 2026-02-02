package com.neotech.lesson13;

public class EkBilgi {

	public static void main(String[] args) {

		int[][] numbers = { { 2, 3, 4, 5, 6 }, { 7, 8 }, { 10, 11, 15 } };

//some additional questions
//NOT OUR TASK: Do I need a nested for loop structure to print the first row?
		
		for (int el = 0; el < numbers[0].length; el++) {
			System.out.print(numbers[0][el] + " ");
		}
		System.out.println();

	}

}
