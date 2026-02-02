package com.neotech.lesson31_Entry;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class PersonTest {

	public static void main(String[] args) {
		
		
	Map<Integer, Person> people = new TreeMap<>();
	
	people.put(3, new Person("Betul", "BT", 27, 100000));
	people.put(2, new Person("Sinem", "SN", 25, 100000));
	people.put(1, new Person("Umut", "UT", 35, 100000));
	
//	System.out.println(people);	 -> error
	
	
	// convert the map to set object
	
	Set<Entry<Integer, Person>> allEntries = people.entrySet();
	
		for(Entry<Integer, Person> entry : allEntries) {
			
			Integer key = entry.getKey();
			Person value = entry.getValue();
			
			System.out.println(key + " -> " + value.firstName + " " + value.lastName );
	
			value.printDetails();
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
