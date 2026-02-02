package com.neotech.lesson10;

public class EasyPatterns {

	public static void main(String[] args) {
		//*****
		//****
		//***
		//**
		//*
		
		// long way 
		
//		for (int i = 0; i < 5; i++) {
//			
//			System.out.print("*");
//		
//		} System.out.println();
//		
//        for (int i = 0; i < 4; i++) {
//			
//			System.out.print("*");
//		
//		} System.out.println();
//        
//        for (int i = 0; i < 3; i++) {
//			
//        	System.out.print("*");
//        	
//        } System.out.println();
//        
//       for (int i = 0; i < 2; i++) {
//			
//			System.out.print("*");
//		
//		} System.out.println();
//		
//      for (int i = 0; i < 1; i++) {
//			
//			System.out.print("*");
//		
//		} System.out.println();
		
		// short way
		
		
		
		for(int row = 5; row > 0; row--) {
			
			for (int column = 0; column < row; column++) {
				
			System.out.print("1");	
			}
			
			System.out.println();
			
		}
		

	}

}
