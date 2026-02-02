package com.neotech.lesson34_TrtCatchAndExceptionsHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class HandlingExceptions {

	public static void main(String[] args)  {
		
	String path = "";
	
	try {
		FileInputStream fis = new FileInputStream(path);
	} catch (FileNotFoundException e) {
		
	//	e.printStackTrace();
		System.out.println("FileNotFound Exception caught!!");
	}
	
	
	
	int a = 5;
	int b = 0;
	
	try {
		System.out.println(a/b);
	} catch (Exception e) {
	
//		e.printStackTrace();
		System.out.println("ArithmeticException caught!!");
	}
		
		
		
		
		
		
		
	System.out.println("End of the code");	
		
		
		
		
		
		
		
		
		
		

	}

}
