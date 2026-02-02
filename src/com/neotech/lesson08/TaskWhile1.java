package com.neotech.lesson08;



public class TaskWhile1 {

	public static void main(String[] args) {
		// How can I print only even number from 50 to 1???
		
				//50 48 46 44.......2
				//this tells me: 
					//the first number should be 50
					//the last number should be 2
		int x = 50;
		
		while(x > 1) {
			System.out.print(x + " ");
			x = x-2;  // x-=2;  // x--;
		}
		System.out.println();
		
		// 2nd way
		
		int y= 50;
		while(y > 1) {
			System.out.println();    //since this loop will go through all these values: 50, 49, 48, 47....
			if(y % 2 == 0) {           //we need an if condition to only print them if they are even
				System.out.print(y + " ");            
			} y--;
			
		}
		
		
		
		
		

	}

}
