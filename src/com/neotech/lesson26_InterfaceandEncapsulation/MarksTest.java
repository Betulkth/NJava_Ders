package com.neotech.lesson26_InterfaceandEncapsulation;

public class MarksTest {

	public static void main(String[] args) {
		
		
		StudentA stA = new StudentA(55, 70, 85);
		
		//runtime polymorphism -> overriding
		Marks m = new StudentA(60, 80, 90);
		
		StudentB stB = new StudentB(55, 75, 85, 95);
		
		//runtime polymorphism -> overriding
		Marks m2 = new StudentB(95, 45, 85, 85);
		
		Marks [] mrks = {stA, m, stB, m2} ;
		
		for(Marks el : mrks) {
			System.out.println(el.getAverage());
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
