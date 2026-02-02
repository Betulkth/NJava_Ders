package com.neotech.lesson08;

public class IncrementAndDecrement {

	public static void main(String[] args) {
		
		
		int x = 5;
		x = x + 1;
		x += 1;
		
		x++;  // post-increment add 1 to x
		++x;  // pre-increment
		
		x--;  // post-decreement subtract 1 from x
		--x;  //pre-decreement
		
		
		int y = 10;
		
		System.out.println(y++); //there are two things happening here!!!!!
		// post-increment:
		//the first action is print y
		//the second action is increment it
		
		
		int z = 10;
		
		int w = z++;
		
		System.out.println(z); //prints the incremented value
		System.out.println(w); //prints the value before we increment
		
		
		
		
		
		
		

	}

}
