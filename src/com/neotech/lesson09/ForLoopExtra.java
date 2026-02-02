package com.neotech.lesson09;

public class ForLoopExtra {

	public static void main(String[] args) {
		
		System.out.println("print the numbers from 21 to 30");
		
		for(int i = 21; i <= 30; i++) {
			System.out.print(i + " ");
		}
		
		
		
		System.out.println("\nPrint the Even numbers from 20 to 1");
		
		for(int i = 20; i >1; i -= 2) {
			System.out.print(i + " ");
		}
		
		System.out.println("\nPrint the ODD numbers from 0 to 10");
		
		for(int i = 1; i <= 10; i+=2) {
			System.out.print(i + " ");
		}
		
		
		// 2nd Way:
		
		for(int i = 0; i <= 10; i++) {
			if(i % 2 == 1)
			System.out.println( i + " ");
		}
		System.out.println("\ncalculate the sum of Odd numbers from 0 to 10");

		int sum =0;
		for(int i = 1; i <= 10; i += 2){
			sum += i;
		}
		
		System.out.println("sum is: " + sum);
		
		
		
	}

}
