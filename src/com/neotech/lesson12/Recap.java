package com.neotech.lesson12;

import java.util.Arrays;

public class Recap {

	public static void main(String[] args) {

    
		
		int [] grades = new int[5]; //{0, 0, 0, 0, 0}
		
		System.out.println("The size of this array is: " + grades.length);
		
		System.out.println("Grade with index 3 is: " + grades[3]);
		
		System.out.println("Second grade in my array is " + grades[1]);
		
		//  0  1  2  3  4
		// [0, 0, 0, 0, 0]
		
		grades[3] = 90;
		
		System.out.println("Grade with index 3 is: " + grades[3]);
		
		System.out.println("--------------------------------------------");
		
	//  0  1  2  3  4
	// [0, 0, 0, 90, 0]
		
		// error grades[5] = 100; // error
		
		grades[2] = 100;
		grades[4] = 95;
		grades[1] = 85;
		grades[0] = 80;
		
	//  0  1  2  3  4
	// [80, 85, 100, 90, 95]
		
		// Can I find the average of the grades ??
		
		// First and long way:
		
		int total = grades[0] + grades[1] + grades[2] + grades[3] + grades[4];
		
		System.out.println("Sum of all grades is: " + total);
		
		int average = total / 5;
		
		System.out.println("Average of all grades is: " + average);
		
		System.out.println("--------------------------------------------");
		
		// Second and smart way:
		
		int sum = 0;
		
		for (int i = 0; i < grades.length; i++) { // burasi onemli. kod degistiginde size da degisebilir. o yuzden length ile degisiklikleri kapasayabiliriz.
			sum += grades[i];
		} System.out.println("Sum of all grades is: " + sum);
		
	
		System.out.println("Average of all grades is: " + sum/grades.length); // burasi onemli. kod degistiginde size da degisebilir. o yuzden length ile degisiklikleri kapasayabiliriz.
		
		System.out.println("--------------------------------------------");
		
		String [] cities = {"Boston", "Istanbul", "Madrid", "Beirut", "Chicago", "Paris"};
		
		System.out.println("The length of the array is: " + cities.length);
		
		System.out.println("--------------------------------------------");
		
		// how can I print the last city
		
		System.out.println("The last city is: " + cities[4]); // this is not true anymore
		
		int lastIndex = cities.length - 1;
		
		System.out.println("The last city is: " + cities[lastIndex]);
		
		System.out.println("--------------------------------------------");
		
		// how fo I print the city names on the screen??
		
		for(int i = 0; i < cities.length; i++) {
		System.out.print(cities[i] + ", ");	
		}
		
		System.out.println();
		
		// how do I print the city names in reverse order:
		
		for(int i = lastIndex; i >= 0; i--) {
			System.out.print(cities[i] + ", ");		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
