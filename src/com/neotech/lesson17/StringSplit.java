package com.neotech.lesson17;

import java.util.Arrays;

public class StringSplit {

	public static void main(String[] args) {
		
		// split()
		
		String sentence = "Today is Thursday and we're learning Java!";
		
		String [] splitIntro = sentence.split("Today");
		
		for(String word : splitIntro) {
			System.out.print(word + "-");
		}
		System.out.println();

		System.out.println("The sentence has " + splitIntro.length + " words");
		
		
		System.out.println("---------------------------------------");
		
		String ornek = "Today we are in Albuquerque!";
		
		String [] splitOrnek = ornek.split("we are");
		
		for(String word : splitOrnek) {
			System.out.print(word + "+");
		}
		System.out.println();
		
		System.out.println("The sentence has " + splitOrnek.length + " words");
		
		
		System.out.println("---------------------------------------");
		
		
//		String sentence = "Today is Thursday and we're learning Java!";
		String [] array = sentence.split("y");
		
		
		for(int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " + ");
		}
		
		
		System.out.println();
		
		System.out.println("---------------------------------------");
		
		// we can use reg exp. (regex) as a split criteria
		
		String list = "1Betul2Max3Zoe4Madi";
		
		String[] names = list.split("[0-9]");  //[1234] [1-4] 
		
		for(String name : names) {
			
			System.out.print(name + "\t");  // a tab space: more than one space
			
		}
		System.out.println();
		
		//can I print an array directly?
		
		//Arrays is a array utility class
				
		System.out.println(Arrays.toString(names));
	
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
