package com.neotech.lesson29_SetInterface;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

//		HashSet<String> h1 = new HashSet<>();
//		Set<String> s1 = new HashSet<>();

		
		
		HashSet<String> breakfast = new HashSet<>();
		
		breakfast.add("eggs");
		breakfast.add("cheese");
		breakfast.add("tea");
		breakfast.add("coffee");
		breakfast.add("eggs");
		
		//adding a duplicate -- will be ignored 
		//- there is already a cheese element in the set
		// no duplicate
		// yes null, allows the null element
		// karisik siralama, no promised order
		
		breakfast.add("cheese");
		breakfast.add(null);
		
		int size = breakfast.size();
		System.out.println("The size of the set is: " + size);
		
		System.out.println(breakfast);
		
		// how we can print them?
		// With enhanced loop
		
		for(String el : breakfast) {
			System.out.print(el + " ");
		}
		System.out.println();
		
		// With iterator
		
		Iterator<String> it = breakfast.iterator();
		
		while(it.hasNext()) {
			
			String str = it.next();
			System.out.print(str + " ");
			
			//using .next() since I only want to use each object only once
			//System.out.print(it.next() + " ");
		}
		
		System.out.println();
		
		
		
		
	}

}
