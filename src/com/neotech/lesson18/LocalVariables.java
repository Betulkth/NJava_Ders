package com.neotech.lesson18;

public class LocalVariables {
	
	
	
	void method1() {
		
		String name = "Ameen";
		int age = 25;
		System.out.println(name);
		System.out.println(age);
		
	} // the local variables are destroyed here

	void method2() {
		String name = "Elma";
		System.out.println(name);
	}
	
	
	
	public static void main(String[] args) {
		
		
		LocalVariables lv = new LocalVariables();
		
		lv.method1();
		lv.method2();
		
		// System.out.println(name);
		
		boolean flag = true;
		
		// the lifetime of the local variable flag is the lifetime of the main method
		// when main method finished execution, flag is also destroyed
		
		if(flag == true) { // the lifetime of if statement starts here
			String answer = "yes"; // locl to if statement only, not the main method
			System.out.println(flag);
		} 
		// the lifetime of if statement ends here
		
	//	System.out.println(answer); bunu yazdirmayacak
		
		System.out.println(flag); // flag is local to main method

		System.out.println("-------------------------------");
		
		for(int i = 0; i <5; i++) {
			System.out.println(i);
		}
		
		// can I use i here?
		// no we can not. Its lifetime ends with the for loop
		
		for(int i =0; i< 5; i++) {
			
			for(int j = 0; j<5; j++) {
				
				System.out.print(i + " + " + j);
			}
			
			System.out.println(i); // bu yazidirilacak
	//		System.out.println(j); // bu yazdirilmicak cunku ilk loopun disindayiz
		}
		
		
	}

}
