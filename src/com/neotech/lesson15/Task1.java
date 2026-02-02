package com.neotech.lesson15;

public class Task1 {

	// A method with a non void return value type is called a
	// function; a method with a void return value type is called a procedure.

	// ➔ Create a method that will take 2 parameters as numbers and prints which
	// number is larger.

	void larger(int a, int b) {

		if (a > b) {
			System.out.println(a + " is larger than " + b);
		} else if(b > a) {
			System.out.println(b + " is larger than " + a);
		} else {
			System.out.println("The numbers are equal " + a);
		}

	}
	
// My way:
//	public static int printMethod(int numA, int numB) {
//		
//		int result;
//
//		if (numA > numB) {
//			result = numA;
//			System.out.println(numA + " is the largest");
//
//		} else {
//			result = numB;
//			System.out.println(numB + " is the largest");
//		}
//		return result;
//	}
//
//	public static void main(String[] args) {
//		
//		Task1 task = new Task1();
//		task.printMethod(5, 9);
//		return;
//	}
	
	// return way:
	
//void largestNumber(int a, int b){
//		
//		//int result;
//		
//		if(a > b) {
//			//result = a;
//			System.out.println(a + " is larger than " + b);
//		} else if (b > a) {
//			//result = b;
//			System.out.println(b + " is larger than " + a);
//		} else {
//			System.out.println("The numbers are equal" + a);
//		}
//		
//	}
//	
//		
//	public static void main(String[] args) {
//	
//		Task1Devam task = new Task1Devam();
//		
//		task.largestNumber(5, 17);
//
	
	
}
