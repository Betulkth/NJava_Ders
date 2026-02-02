package com.neotech.lesson29_SetInterface;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetFamily {

	public static void main(String[] args) {

		// HashSet --> no duplicates, 
		// no insertion order, karisik siralama
		// accepts null element
		
		Set<String> veggies = new HashSet<>();
		
		veggies.add("cucumber");
		veggies.add("eggplant");
		veggies.add("tomato");
		veggies.add("onion");
		veggies.add("potato");
		//veggies.add(null);
		
		System.out.println(veggies);
		// isimler sirasiyla yazdirilmadi, karisik olarak yazdirildi
		
		
		// Set<String> veggies = new HashSet<>();
		// Set is an interface --> has no implementation
		// whatever action is performed, it is defined by the type of object casted
		
		
		// LinkedHashSet --> no duplicates, 
		// maintains insertion order
		// accepts null element
		Set<String> fruits = new LinkedHashSet<>();
		
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("mango");
		fruits.add("orange");
		//fruits.add(null);
		
		System.out.println(fruits);
		// isimler sirasiyla yazdirildi
		
		
		// TreeSet  --> no duplicate, 
		// ascending order(alfabetik sira)
		
		Set<String> food = new TreeSet<>();
		
		food.add("soup");
		food.add("egg");
		food.add("fish");
		
	    food.addAll(veggies);
		food.addAll(fruits);
//		food.add(null);
		food.add("");  // empty string is different than null, it will be accepted
		// but it will put in the first place on the list
		
		// i will get an error bc HashSet and LinkedHashSet accept null but
		// Treeset will not accept it
		
		System.out.println(food);
		
		
		
		
	}

}
