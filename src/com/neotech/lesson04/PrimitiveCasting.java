package com.neotech.lesson04;

public class PrimitiveCasting {
	public static void main(String[] args) {
		
		
		double d1 = 3.7;    //no casting happening here, 3.7 is a double and is assigned to a double variable
		
        System.out.println(d1);
        
      
      //Widening Casting (Implicit/ Automatic) - converting lower data type into higher.
        
        double d2 = 5;     
        System.out.println(d2);

       //compiler error: Type Mismatch, cannot convert from double to int, int num = 5.5; 
        
        
      //Narrowing Casting (Explicit/ Manual) - converting higher data type into lower.
		
		
      //if I do this, I am telling Java, I am sure, I want it to be stored in an int
        
      		int num2 = (int) 6.5;
      		System.out.println(num2);
      		
      		
      		byte b1 = (byte) 4578;
      		System.out.println(b1);
      		
      		
      	
      		double x = 2.7;
      		int y =(int) x;
      		System.out.println(y);
      		
      		int num3 = 50;
      		byte b2 = (byte) num3;
      		System.out.println(b2);
      		
      		long L1 = 17l;
      		int num5 = (int) L1;
      		System.out.println(num5);
      		
      		long L2 = 12354646544l;
      		int number = (int) L2;
      		System.out.println(number);
      		
      		int num6 = 250;
      		float f1 = (float) num6;
      		System.out.println(f1);
      		
      		float f2 = num6;
      		System.out.println(f2);
      		
      		
      		
      		                     
      		
		
		
	}

}
