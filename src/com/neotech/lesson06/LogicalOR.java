package com.neotech.lesson06;

public class LogicalOR {
	public static void main(String[] args) {
		
		
		// -> || 'Veya' anlamindadir.
		// if a person has any kind of allergy, say you have allergies
		// otherwise say you are healthy
		
		
		boolean hasAllergy = false;
		boolean peanutAllergy = true;
		boolean lactoseAllergy = true;
		boolean beeAllergy = true;
		boolean seaFoodAllergy = true;
		
		
		if(hasAllergy && peanutAllergy || lactoseAllergy || beeAllergy || seaFoodAllergy) {
			System.out.println("You are allergic to something");
		} else {
			System.out.println("You are not allergic to anything");
		}
		
		
		
		
		
		
		
		
		
		
		
	}

}
