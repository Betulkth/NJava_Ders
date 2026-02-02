package com.neotech.lesson09;

public class ForLoop {

	public static void main(String[] args) {
		
		//printing numbers from 1 to 10 
		
		int num = 1;
		while(num <= 10) {
			System.out.print(num + " ");
			num++;
		}
		
		
		System.out.println("-------------------------------------------------");
		
		// in this case I know exactly how many times I have to iterate
		// for such cases, use the for loop.
		
		// in a for loop we have 3 sections: initialization, condition, and increment
		
		for(int i = 1; i <= 10; i++) {
			System.out.print(i + " ");
		}
		
		// int only should be inside of the loop otherwise java will not except
		

	}

}
