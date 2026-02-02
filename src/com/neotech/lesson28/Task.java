package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class Task {

	public static void main(String[] args) {
		// Create arrayList with 6 different words.
		// Remove every word that end with 'e'. Use iterator.
		
		
		ArrayList<String> words = new ArrayList<>();
		
		words.add("coffee");
		words.add("three");
		words.add("tree");
		words.add("toy");
		words.add("window");
		words.add("plate");
		
		System.out.println(words);
		
		Iterator<String> it = words.iterator();
		
		while(it.hasNext()) {
			
			String word = it.next();
			 
			if(word.endsWith("e")) {
				it.remove();
			}
			
			
			
		}
		System.out.println();
		
		System.out.println(words);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

	}

}
