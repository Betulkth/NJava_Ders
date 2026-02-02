package com.neotech.lesson26_InterfaceandEncapsulation;

public abstract class Marks {

	/*
	 * We have to calculate the average of marks obtained in three subjects by student A and by student B. 
	 * Create a class 'Marks' with an abstract method 'getAverage' that will be returning the average of marks. 
	 * Provide implementation of the abstract method in classes 'StudentA' and 'StudentB'.
	 * The constructor of StudentA takes the marks of three subjects as parameters
	 * and the constructor of StudentB takes marks of four subjects as parameters.
	 * Test your code.
	 */

	// abstract method olmasi icin -> classin da abstract olmasi gerekir.

	public abstract int getAverage();

}

class StudentA extends Marks {

	int Mark1;
	int Mark2;
	int Mark3;

	StudentA(int Mark1, int Mark2, int Mark3) {
		this.Mark1 = Mark1;
		this.Mark2 = Mark2;
		this.Mark3 = Mark3;

	}

	public int getAverage() {
		
	
		return (Mark1+Mark2+Mark3)/3;
	}

}

class StudentB extends Marks{
	
	int Mark1;
	int Mark2;
	int Mark3;
	int Mark4;
	
	StudentB(int Mark1, int Mark2, int Mark3, int Mark4) {
		this.Mark1 = Mark1;
		this.Mark2 = Mark2;
		this.Mark3 = Mark3;
		this.Mark4 = Mark4;

	}
	
public int getAverage() {
		
		
		return (Mark1+Mark2+Mark3+Mark4)/3;
	}
	
	
	
	
	
	
	
	
}































