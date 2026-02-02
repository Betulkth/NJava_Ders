package com.neotech.lesson09;

public class BreakAndContiniue {

	public static void main(String[] args) {
		
		
		System.out.println("Print numbers from 1 to 10 untill 5 is hit");

		for(int i = 1; i <=10; i++) {
			if(i == 5) {
			break;
			}
		
		System.out.println(i + " ");
		
		}
		
		System.out.println("----------- Continue -----------");
		
		
		for(int i = 1; i <=10; i++) {
			if(i == 5) {
			continue; // mean jump to the another one (Skip)
			}
		
		System.out.println(i + " ");
		
		}
		
		
		
		
	}

}
