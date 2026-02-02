package com.neotech.lesson12;

import java.util.Arrays;

public class RetrieveElements {

	public static void main(String[] args) {
		
		
		char[] grades = {'A', 'B', 'C', 'D', 'F'};
		
		// How do I get the values of the array??
		
		System.out.println(Arrays.toString(grades));
		
		// 1st way:
		
		for(int i = 0; i < grades.length; i++) {
			
			System.out.print(grades[i] + ", ");
		}
		
		// 2nd way: enhanced ( gelistirilmis ) for loop:
		
		System.out.println();
		
		
		for(char grade : grades) {
			System.out.print(grade + ", ");
		}
		
		// the only disadvantage is no reverse option
		
		System.out.println("--------------------------------------------");
		
		
		String [] fruits = {"Apple", "Orange", "Cherry", "Banana", "Grape"};
		
		// I want to write the names of the fruits, but if the fruit is orange
		// I want to tell that its my favorite fruit
		
		// 1st way:
		
		for(int i = 0; i < fruits.length; i++) {
			
			if(fruits[i].equals("Orange")) {
					System.out.println("Orange is my favorite fruit");	
			} else {
				System.out.println(fruits[i]);
			}
			
		}
		
		System.out.println("--------------------------------------------");
		
		// 2nd enhanced for loop
		for(String fruit : fruits) {
			
			if(fruits.equals("Orange")) {
				
				System.out.println("Orange is my favorite fruit");	
				
			} else {
				System.out.println(fruit);
			}
		}
		
		System.out.println("--------------------------------------------");
		
		// how do i print my array
		
		System.out.println(Arrays.toString(fruits));
		
	
	}

}
