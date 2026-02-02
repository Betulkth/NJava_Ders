package com.neotech.lesson15;

public class MathClass {

	public static void main(String[] args) {
		
		Calculater cal = new Calculater();
		
		
		cal.addition(5, 8);
		cal.addition(6, 5);
		cal.multiply(6, 8);
		cal.divide(8.5, 7.47);
		
		System.out.println("-----------------------");
		
		Calculater cal2 = new Calculater();
		
		cal2.addition(9, 6);
		cal2.multiply(6, 3);
		cal2.divide(10, 5);
		
		

	}

}
