package com.neotech.lesson23;

public class AnimalTest {

	public static void main(String[] args) {
		
		
		Animal a = new Animal();
		
		a.eat();
		a.sleep();
		a.sleep("dog");
		
//		animal.run(); //this method is only on the child class (Tiger)
		
		System.out.println("--------------------");
		Tiger t = new Tiger();
		
		t.eat();
		t.sleep();
		t.sleep("cat");
		t.run();
		
		System.out.println("--------------------");
		// !!! CASTING !!!
		
		// primitive casting
		int i =3;
		double d = (int) 3.5;
		
		
		System.out.println("--------------------");
		//CASTING WITH OBJECTS
		
		// Tiger t1 = new Tiger();
		
		//create a tiger object, assign it to an Animal object
		// up casting:
		Animal a1 = new Tiger();
		
		//a1 is of Animal type, but has a Tiger object assigned to it
		// we are saying that tiger is an animal????
		
		a1.eat();
		a1.sleep();
		// a1.run(); 
		//compiler error - object a is of Animal type, it can 
		//only see what is declared in the Animal class
		
		//When casting Tiger as an Animal object we are able 
				//to access all methods of the Animal class
				//But if we have an overriding method in the Tiger class, 
				//that takes priority on runtime.
		
		
		//Can we downcast???
				//Yes we can!!!
				//But we have to be careful
			//	Tiger t = (Tiger) new Animal();
				//this is not SAFE
				
				
				//it is safe to downcast upcasted objects
				
				//a is of Animal type, but I can downcast it to a Tiger
				Tiger t1 = (Tiger) a;
				t1.eat();
				t1.sleep();
				t1.run();
				
		

	}

}
