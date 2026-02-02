package com.neotech.lesson05;

public class ElseIfCondition {
public static void main(String[] args) {
	
	double d1 = 55;
	double d2 = 35.5;
	
	if (d1 > d2) {
		System.out.println("Number " + d1 + " is larger than " + d2);
	} 
	else if (d1 < d2) {
		System.out.println("Number " + d2 + " is larger than " + d1);
	}else {
			System.out.println("Number " + d1 + " is equal to " + d2);
		}
 
	
	
}
}
