package com.neotech.lesson14;

public class Animal {

	public static void main(String[] args) {
		
		    Dog Husky = new Dog();
			Dog Bulldog = new Dog();
			Dog Labrador = new Dog();
		
			Husky.breed = "Alaskan Malamute";
			Husky.color = "White";
			Husky.sex = "Male";
			
			System.out.println("Dog breed is: " + Husky.breed + ", " + "color is: " + Husky.color + ", " + "sex is: " + Husky.sex);
			Husky.eat();
			Husky.run();
			Husky.sleep();
			
			System.out.println();
			
			Bulldog.breed = "French";
			Bulldog.color = "Black";
			Bulldog.sex = "Female";
			
			System.out.println("Dog breed is: " + Bulldog.breed + ", " + "color is: " + Bulldog.color + ", " + "sex is: " + Bulldog.sex);
			Bulldog.eat();
			Bulldog.run();
			Bulldog.sleep();
			
			System.out.println();
			
			Labrador.breed = "English";
			Labrador.color = "Orange";
			Labrador.sex = "Male";
			
			System.out.println("Dog breed is: " + Labrador.breed + ", " + "color is: " + Labrador.color + ", " + "sex is: " + Labrador.sex);
			Labrador.eat();
			Labrador.run();
			Labrador.sleep();
		
		

	}

}
