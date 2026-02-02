package com.neotech.lesson30_Map;

import java.util.HashMap;
import java.util.HashSet;

/*    
 * ITERATOR:
 *  -> forEach();
 *  -> iterator(); 
 *  -> .remove();
 *  
 *    Collection:      
 *  -> clear, add, addAll, contains, isEmpty, remove, size, toArray
 *  
 *  A.List -> indexOf(), sort();
 *                  add, addAll();
 *                  yes duplicates
 *  - ArrayList             - LinkedList   
 * Boxing the data          Hold data and pointing
 * Fast to read             Slow to read
 * Slow to modify           Fast modify
 * good for one time        good for multiple manipulations
 * operations
 *                  
 *  B.Set -> comparator
 *           no duplicates
 *           has no index -> get(); methodu kullanilir
 */


// What is different between LIST and SET
// LIST PRESERVES THE INSERTION ORDER BUT SET DOES NOT
// LIST CONTAINS DUPLICATES, BUT SET CONTAINS UNIQUE ABJECTS

public class MapInterface {

	public static void main(String[] args) {
		
		// Integer, String
		// Integer, Integer
		// String, Integer
		// String, String
		// Character, String
		// ......
		
		HashSet<String> hs = new HashSet<>();
		
		hs.add("Betul");
		
		System.out.println("Set --> " + hs);
		
		// <K, VL>  -----> a pair -----> entry
		// for this hashmap example, key is Integer, and value is String
		
		HashMap<Integer, String> map = new HashMap<>();
		
		map.put(1, "Sinem");
		map.put(2, "Umut");
		map.put(3, "Paul");
		map.put(null, null);
		System.out.println(map);
		
		System.out.println("Map --> " + map);
		
		//update the value for key 3
		map.put(3, "Max");
		
		System.out.println(map);
		
		// keys have to be unique, values can have duplicates
		  // keys ---> definition of SET
		  // values ---> definition of LIST
		// Combination of set&list
		// Map has same methods like Set and List..!!
		
		boolean b = map.isEmpty();
		System.out.println(b);
		
		
		System.out.println(map.size());
		
		//if the key exists, this will update. 
				//If the key does not exist, this will add a new pair/entry
		map.put(15, "Paul");
		
		map.put(9, "Fasry");
		map.put(7, "Emrah");
		
		System.out.println(map);
		
		
		
		// how do I get values?
		System.out.println(map.get(3));
		
		String name = map.get(3);
		System.out.println(name);
		
		// how do I replace a value
		
		System.out.println(map.replace(3, "Madi"));
		
		System.out.println(map);
		
		// how do I remove an entry?
		System.out.println("Removing by key: " + map.remove(15));
		
	
		System.out.println("Removing by key and value: " + map.remove(9, "Fasry"));
		// ikisi de ayi gorevi goruyor
		System.out.println(map);
		
		
		
		
		// check if a key is in the map?
		// ikisi de ayi gorevi goruyor
		
		System.out.println(map.containsKey(2));
		
		
		boolean containsValue = map.containsValue("Emrah");
		System.out.println("Contains Emrah: " + containsValue);
		
		
		
		
		
		
	}
	
	
	
}













