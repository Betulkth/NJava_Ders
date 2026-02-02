package com.neotech.lesson09;

public class Homework {

	public static void main(String[] args) {
		
		/*
		 * ➔ Write a program using while loop, that calculates the sum of the even numbers between 0 and 10.
		 */
		
		
     //System.out.println(2 + 4 + 6 + 8 + 10);
	// for small number this will work	
		
		//defining a loop:
		//we start at 0 and go up to 10
		//chcek if the  number is even
		//if yes, add it to the final result
		
		
		
		int i = 0;
		int sum = 0;
// 1st Way
		
		while(i <=10) {
			if(i % 2 == 0) {
			sum += i; 
			}
			i++;
		}
			System.out.println("1sum is: " + sum);
			
// 2nd Way
// I still have to go through numbers from 0 to 10
// since I dont need to odd number, I will skip then
// by adding 2 to my reference number
			
			int m = 0;
			int sum2 = 0;
			while(m <= 10) {
				sum2 += m;
				m += 2;
			}
		
			System.out.println("sum2 is: " + sum2);
		
		
		
		
	}

}
