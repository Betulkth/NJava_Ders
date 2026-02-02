package com.neotech.lesson28;

import java.util.Iterator;
import java.util.LinkedList;

public class FoodTest {

	public static void main(String[] args) {
		
		LinkedList<Food> obj = new LinkedList<>();
		
		
		/*
		 * LinkedList kullanrak Food sub class objelerini sirasiyla yazdiracagiz
		 */
		obj.add(new MexicanFood("Taco", "Nachos", 1000));
		obj.add(new TurkishFood("Baklava", "Sarma", 800));
		
		for(Food el : obj) {
			System.out.println(el.foodType + " " +  el.ingredients + " " +  el.calories);
		}
		
		System.out.println();
		Iterator<Food> it = obj.iterator();
		
		while(it.hasNext()) {
			Food str = it.next();
			System.out.println(str.foodType + " " +  str.ingredients + " " + str.calories);
		}
		
		
		
		
		
		
		
		

	}

}
