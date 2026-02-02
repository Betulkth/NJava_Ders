package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIterator {

	public static void main(String[] args) {
	   
		// Iterator (yinelemek,tekrarlamak) -> Interface
		// ArrayList coming from -> Iterator
		
		
		
		
		ArrayList<String> choco = new ArrayList<>();
		
		choco.add("hershey");
		choco.add("Kinder");
		choco.add("Godiva");
		choco.add("Ulker");
		
		ArrayList<String> sweets = new ArrayList<>();
		
		sweets.add("Baklava");
		sweets.add("Treleche");
		sweets.add("Cheesecake");
		
		// add all choco items in sweets list
		
		sweets.addAll(choco);
		System.out.println(sweets);
		System.out.println(choco);
		
		// how to we iterate collections:
		// we can use loops(indexed or enhanced for loop) or any loop you like
		
		//2. way: Using an iterator object
		
		Iterator<String> it = sweets.iterator();
		
		// it.hasNext();  --> checks if there is a next element in list
		
		while(it.hasNext()) {  // .hasNext() ->checks is there any other item in the list - bir sonraki elementin olup olmadigini soyluyo
			String element = it.next(); // .next(); -> getting the value from the item - bir sonraki elemente gec diyor
			System.out.print(element + " ");
			
			if(element.equals("Kinder")) {
				it.remove();  // hoca bunu farkli bi sekilde yapti
			}
		}
		
		
		System.out.println();
		System.out.println(sweets);
		
		
		
		for(String el : sweets) {
			System.out.print(el + " ");
		}
		
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		

	}

}
