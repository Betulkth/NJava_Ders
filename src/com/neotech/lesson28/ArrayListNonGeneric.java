package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListNonGeneric {

	// ArrayList can not have primitive data -> int(false)  --> Integer(true)
	public static void main(String[] args) {
		
		
		// generic ArrayList
		ArrayList<Double> numbers = new ArrayList<>();
		
		numbers.add(3.2);
		numbers.add(4.5);
		numbers.add(3.3);
		numbers.add(6.5);
//		numbers.add("Betul");   -> you can not store String to double (compile error)
//		numbers.add(5);         -> you can not store integer to double
		
		System.out.println(numbers);
		
		// lets replace the item -> set Method
		numbers.set(1, 4.4);
		
//		numbers.set(3, 2.2);  -> run time error, IndexOutofBoundsException
		
		// Lets remove an item from the list using index number
		numbers.remove(1);
		System.out.println(numbers);
		
		// lets remove an item from the list using the object -> double object(primitive)
		numbers.remove(3.4);
	//	numbers.remove(new Double)
		
		ArrayList<Integer> intArray = new ArrayList<>();
		
		intArray.add(1);
		intArray.add(2);
		intArray.add(1);
		intArray.add(2);
		intArray.add(1);
		
		intArray.remove(1);
		intArray.remove(Integer.valueOf(1));
		// lets remove an item from the list using the object -> Integer(non-primitive)
		
		System.out.println(intArray);
		
		
		// lets find an element in the list
		System.out.println(intArray.get(1));
		
		// for loop
		
		for(int i=0; i<numbers.size(); i++) {
			System.out.print(numbers.get(i));
		}
		System.out.println();
		
		for(Double el : numbers) {
			System.out.print(el + " ");
		}
		
		System.out.println();
		
		
		Iterator<Double> it = numbers.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + "-");
		}
		
		System.out.println();
		
		// Non-generic ArrayList (the type is not specified)
		// specifiying an type is importaant!!!!!!!!!!!!!
		ArrayList a1 = new ArrayList();
		
		a1.add("betul");
		a1.add("Sinem");
		a1.add(5);
		a1.add(3.4);
		a1.add("$");
		
		// generic ArrayList
				ArrayList<Double> numbers2 = new ArrayList<>();
		
		
				// for for loop item type?
				
				for(Object item : a1) {
					System.out.print(item + " ");
				}
				
				Iterator<Object> it2 = a1.iterator();
				
				while(it2.hasNext()) {
					System.out.print(it2.next() + " ");
				}
				
				
				System.out.println();
				
				
				
				
				
				

	}

}
