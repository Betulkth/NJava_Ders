package com.neotech.lesson30_Map;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class OtherMaps {

	public static void main(String[] args) {

		// TreeMap: will order pairs alfabetically according to the key

		Map<String, Integer> groceries = new TreeMap<>();

		groceries.put("banana", 1);
		groceries.put("tomato", 2);
		groceries.put("apple", 3);
		groceries.put("milk", 4);
		groceries.put("sugar", 5);
		groceries.put("bread", 6);
		
		System.out.println(groceries);
		
		Set<String> keys = groceries.keySet();
		System.out.println(keys);
		
		System.out.println();
		
		Collection<Integer> values = groceries.values();
		System.out.println(values);
		
		System.out.println();
		
		// key alfabetik siraya gore values gruplanir
		
		// [3, 1, 6, 4, 5, 2]
		
		//iterate through keys:
		
		for(String el : keys) {
			System.out.print(el + " ");
		}
		System.out.println();
		
		System.out.println();
		//iterate with iterator (values)
		
		Iterator<Integer> it = values.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		} 
		System.out.println();
		
		
		
		
		
		
		
		
		
		

	}

}
