package com.neotech.lesson08;

public class PreAndPostIncrement {

	public static void main(String[] args) {
		
//		++a
//		--a
//		a++
//		a--

		int x;
		int y = 20;
		
		x = y++;
		System.out.println(x);
		System.out.println(y);
		//this is a post increment:
			//1. Perform the operation --- assign the value of y to x
			//2. Apply the increment --- increase the value of y by 1
		
		//this is how that line would look in two lines of code:
				//	x = y;
				//	y += 1;
		
		int a;
		int b = 10;
		
		a = ++b;
		System.out.println(a);
		System.out.println(b);
		
		int c;
		int d = 5;
		
		c = d--;
			//post-decrement
				// c = d;
				// d -= 1;
		System.out.println(c);
		System.out.println(d);
		
		int e;
		int f = 8;
		
		e = --f;
			//there are two operations: assignment, decrement
				//f -= 1  ---> f = 7
				//e = f	  ---> e = 7
		
		System.out.println(e);
		System.out.println(f);
		
		
		

	}

}
