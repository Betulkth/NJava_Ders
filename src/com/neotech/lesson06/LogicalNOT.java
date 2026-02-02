package com.neotech.lesson06;

public class LogicalNOT {
public static void main(String[] args) {
	
	// ! (NOT) -> it will reverse the value of the boolean 
	// != -> not equal
	// == esitse
	
	boolean b1 = !true; // -> false
	System.out.println(b1);
	
	boolean b2 = !false; // -> true
	System.out.println(b2);
	
	// negate an expression that produces a boolean
	System.out.println(!(6<4)); // -> true
	
	boolean isCold = !true;  // -> false, hot
	
	if(!isCold) {    //true
		System.out.println("Its hot");
	}
	
	//That means it was already hot in the beginning. it was set to be not cold which means hot, and you continue.
	
	int x = 13;
	
	if(x == 12) {
		System.out.println("x is 12");
	} else {
		System.out.println("x is not 12");
	}
	
	if(x != 12) {
		System.out.println("x is not 12");
	}
	
	
	
	
	
	
}
}
