package com.neotech.lesson08;

import java.util.Scanner;

public class Recab {
	public static void main(String[] args) {
		// find the largest number among three different numbers
		
		Scanner scan = new Scanner(System.in);
		double a,b,c;
		
		System.out.println("Enter three different numbers: ");
		
		a = scan.nextDouble(); 
		b = scan.nextDouble(); 
		c = scan.nextDouble();
		
		if(a > b) {  // a > b
			
			if(a > c) {  // a > c 
				System.out.println(a + " is the largest number!!!");
			} else {  //c > a
				System.out.println( c + " is the largest number!");
			}
		} else {  // b > a
			
		}  if (b > c) {  //b > c
			System.out.println(b + " is the largest number!!!");
		} else {  // c > b
			System.out.println(c + " is the largest number!!!");
		}
		
		
		
		if(a > b && a > c) {
			System.out.println(a + " is the largest number");
		} else if (b > a && b > c) {
			System.out.println(b + " is the largest number");
		} else {
			System.out.println(c + " is the largest number");
		}
		
		
		
}
}