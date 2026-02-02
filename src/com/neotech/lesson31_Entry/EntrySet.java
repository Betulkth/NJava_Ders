package com.neotech.lesson31_Entry;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class EntrySet {

	public static void main(String[] args) {
		
		Map<String, String> countries = new TreeMap<>();
		
		countries.put("France", "Paris");
		countries.put("Turkiye", "Ankara");
		countries.put("Kosova", "Prishtina");
		countries.put("USA", "DC");
		countries.put("Albania", "Tirana");
		countries.put("Italy", "Rome");
		
		System.out.println(countries);
		
		// Map --> Set
		
		 Set<Entry<String, String>> entries = countries.entrySet();
		
		System.out.println(entries);
		
		// print all keys and values in Uppercase
		
		for(Entry<String, String> entry : entries) {
			
			String key = entry.getKey();
			String value = entry.getValue();
			
			System.out.println(key.toUpperCase() + " -> " + value.toUpperCase());
		}
		
		System.out.println();
		
		System.out.println("-------------------");
		// lets do it using an iterator
		
	Iterator<Entry<String, String>> it = entries.iterator();
	
	while(it.hasNext()) {
		
		Entry<String, String > entry = it.next();
		System.out.println(entry.getKey() + " -> " + entry.getValue());
	}
		
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
