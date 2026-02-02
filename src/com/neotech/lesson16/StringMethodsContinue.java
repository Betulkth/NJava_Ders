package com.neotech.lesson16;

public class StringMethodsContinue {

	public static void main(String[] args) {
		
		// contains();
		
		String sentence = "Hope is what you live for!";
		
		boolean responce = sentence.contains("Hope");
		System.out.println(responce);
		
		// How would I check if I want to ignore case?
		
		System.out.println(sentence.toLowerCase().contains("hope"));

		// equals()
		
		String s1 = "Tuesday";
		String s2 = "tuesday";
		
		boolean equal = s1.equals(s2);
		System.out.println(equal);
		
		// equalIgnoreCase()
		
		boolean equal2 = s1.equalsIgnoreCase(s2);
		System.out.println(equal2);
		
		// this is a long way
		boolean equalUsingLower = s1.toLowerCase().equals(s2.toLowerCase());
		
		boolean starts = sentence.startsWith("Hope");
		System.out.println("Does it start with Hope? " + starts);
		
		boolean ends = sentence.endsWith("for");
		System.out.println("Does it ends with for? " + ends);
	}

}
