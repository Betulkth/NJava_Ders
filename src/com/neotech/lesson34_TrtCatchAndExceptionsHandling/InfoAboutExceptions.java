package com.neotech.lesson34_TrtCatchAndExceptionsHandling;

public class InfoAboutExceptions {

	public static void main(String[] args) {
		
		
	String str = "Hello";
	
	// how would be handle this?
	// try and catch
	
	
	try {
	
	char c = str.charAt(13);
	System.out.println(c);
	
	} catch (StringIndexOutOfBoundsException sio) {
		
		//cio is an object
		sio.printStackTrace();
		// java.lang.StringIndexOutOfBoundsException: Index 13 out of bounds for length 5
	
		System.out.println(sio);
		
		System.out.println(sio.getMessage());
		// Index 13 out of bounds for length 5
		
		System.out.println("Do not try to get the wrong index");
	}
		
		
//	System.out.println(c);
		
	int a = 10;
	int b = 0;

	System.out.println(a/b);
		
		
		
		
		
	System.out.println("End of code");	
		
	}

}
