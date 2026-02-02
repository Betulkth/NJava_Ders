package com.neotech.lesson13;

public class Homework3 {

	public static void main(String[] args) {
		// write a program that find the second largest number in the array?

		int[][] numbers = {

				{ 5, 8, 36 }, { 2, 7 }, { 9, 12, 3 }

		};

		int firstLargestNumber = numbers[0][0];
		int secondLargestNumber = numbers[0][1];

		for (int i = 0; i < numbers.length; i++) {

			for (int j = 0; j < numbers[i].length; j++) {

				int num = numbers[i][j];
				if (num > firstLargestNumber) {
					secondLargestNumber = firstLargestNumber;
					firstLargestNumber = num;

				} else if (num > secondLargestNumber && num != firstLargestNumber) {
					secondLargestNumber = num;
				}

			}

		}

		System.out.println("The second largest number is: " + secondLargestNumber);

		System.out.println("---------------------------------------------------");

	}

}
