package com.neotech.lesson15;

public class TestCalcWithReturn {

	public static void main(String[] args) {
	
		CalculaterWithReturn cal = new CalculaterWithReturn();
		
		// addition:
		
		int result = cal.add(6, 3);
		System.out.println(result);
		
		//System.out.println(cal.add(8, 9));
		
		// multiplication:
		
		System.out.println(cal.multiply(8, 8));
		
		// division:
		
		System.out.println(cal.divide(8, 2));
		
		System.out.println("---------------------");
		
		System.out.println(cal.giveMeSomething());  // int return ne ise onu verdi
		
		cal.dontGiveMeAnything(); // void donusu yok ama println ne ise onu yazdirdi
		
		System.out.println(cal.average(8, 7, 6));
		
		// multiply number 2 with result of average (5,7,3)
		
		System.out.println(cal.multiply(2, (int) cal.average(5,7, 3)));

	}

}
