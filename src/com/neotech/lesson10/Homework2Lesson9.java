package com.neotech.lesson10;

public class Homework2Lesson9 {

	public static void main(String[] args) {
		//
		
		
		int num = 1;
		
		while(num <= 50) {
			if(num % 3 == 0) {
				num++;
				continue;
				
			} else {
				System.out.print(num + " ");
			}
			num++;
			
		}
		
		// do-while
		
		int i = 1;
		
		do {
			if(i % 3 == 0) {
				i++;
				continue;
			}
			System.out.println( i + " ");
			
		} while (num <= 50);
		
		// for loop
		
		for(int a = 1; a <=50; a++) {
			
			if (a % 3 == 0) {
				continue;
				
			} System.out.println(a + " ");
		}

	}

}
