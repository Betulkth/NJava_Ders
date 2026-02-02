package com.neotech.lesson09;

public class Task2 {

	public static void main(String[] args) {
		
		/*
		 * print numbers from 1 to 100 in 1 line with space
		 * print numbers from 100 to 1
		 * print even numbers from 20 to 1 (2 ways)
		 * print odd numbers between 20 and 50 (2 ways)
		 */
		
		
		System.out.println("Print numbers from 1 to 100");
		for(int i = 1; i <= 100 ; i++) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		
		System.out.println("Print numbers from 100 to 1");
		for(int num = 100; num >= 1; num--) {
			System.out.print(num + " ");
		}
		
		System.out.println();
		
		System.out.println("Print Even numbers from 20 to 1");
		for(int y = 20; y >= 1; y-= 2) {
			System.out.print(y + " ");
		}
		
		System.out.println();
		
		// 2nd way
		
		System.out.println("Print Even numbers from 20 to 1 (2nd way)");
		for(int y = 20; y >= 1; y--) {
			if(y % 2 == 0) {
				System.out.print(y + " ");
			}
		}

		
		System.out.println();
		
		System.out.println("Print Odd numbers between 20 and 50");
		for(int a = 21; a <= 50; a += 2) {
			System.out.print(a + " ");
		}

		System.out.println();
		
		// 2nd way
		
		System.out.println("Print Odd numbers between 20 and 50 (2nd way)");
		for(int a = 20; a <= 50; a++) {
			if(a % 2 == 1)
			System.out.print(a + " ");
		}

		
		
		
		
		
		
		
		
		
		
	}

}
