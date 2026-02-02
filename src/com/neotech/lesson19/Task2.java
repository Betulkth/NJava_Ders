package com.neotech.lesson19;

public class Task2 {

	
	/*
	 * Create a method that will take a String as a parameter and returns reversed String
	 * 
	 * input (parameter) : String
	 * output : String
	 * functionality : reverse the string
	 * 
	 * Method should be available to all classes within your project --> public 
	 * accessible by class name  --> static
	 * call this method from inside the same class and from a class in another package
	 */

	
	public static String reverse(String word) {
		
		String str = "";
		
		for(int i = word.length()-1; i>=0; i--) {
			str += word.charAt(i);
		}
		return str;
	}
	  
	
	// 2nd way(smart way):
// we can reverse a string with StringBuffer or StringBuilder
// steps: 
// create a StringBuffer object using word
// call the reverse method
// Reverse method will return a StringBuffer object, so just use .toString()
	
        public static String reverse2(String word2) {
        
        	StringBuffer sb = new StringBuffer(word2);
        	String reversedWord = sb.reverse().toString();
        
        	return reversedWord;
        } 



public static void main(String[] args) {
	
	String word = "Thursday";
	
	System.out.println(reverse2(word));
	
	
	
}














}
