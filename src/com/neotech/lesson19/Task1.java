package com.neotech.lesson19;
/*
 * Create a method that will accept an array as parameter and will return the
 * sum of all elements from that array. 
 * Method should be visible only within the same package and 
 * accessible by creating an instance of the class. 
 * Call this method from inside the class and another class in the same package.
 */

public class Task1 {

	// method details:
	// input (parameter): int [] array
	// output (sum of int): int
	// functionality: add all number in the array

	// method should be visible only within the same package(not outside of the
	// package) ---> Default!!
    // it can be also protected but says -> accessible by creating an instance of the class
	// accessible by creating an instance of the class ---> non=static!!!

	int sum(int[] arr) {

		int sum = 0;
		for (int el : arr) {
			sum += el;
		}
		return sum;
	}

	public static void main(String[] args) {

		Task1 obj = new Task1();

		int[] array = { 25, 55, 12, 47, 95 };

		System.out.println("The total sum of the array: " + obj.sum(array));

	}

}
