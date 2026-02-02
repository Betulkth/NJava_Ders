package com.neotech.lesson09;

public class Recap {

	public static void main(String[] args) {
		
		//print good morning 5 times
		
		//not a good solution
//		System.out.println("good morning");
//		System.out.println("good morning");
//		System.out.println("good morning");
//		System.out.println("good morning");
//		System.out.println("good morning");
//		
		
		// we handle the code repetition using loops
		int count = 1;
		while(count <= 50) {
			System.out.println("good morning!");
			//count = count +1;  // burada sunu demis oluyoruz: count ++ ile 1, 1 artirarak gitmesini soyluyoruz
		     count++;                 // bu sayede infinitive looptan kurtulmus oluyoruz. 5 kez olmasi icin sinirlamis oluyoruz 
		
		}
		
		
		System.out.println("------------------------------------------------------");
		
		//using do-while loop
		
		int num = 1;
		
		do {
			System.out.println("Good Morning!");
			num++;
		} while(num <= 5);
		
		
		System.out.println("--------------------------------------");
		
		int n = 10;
		while(n < 5) {
			System.out.println("Today is a wonderfull day(While)");
			num++;
		}
		
		//n=3;
		do {
			System.out.println("Today is a wonderfull day(Do-While)");
			n++;
		} while(n < 5);
		
		//next statement
		
		
		
		

	}

}
