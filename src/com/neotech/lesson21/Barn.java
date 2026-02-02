package com.neotech.lesson21;

public class Barn {

	public static void main(String[] args) {

		Animal a = new Animal();

		// features:
		a.name = "Leo";
		a.color = "Gray";
		a.age = 3;
		a.weigth = 25;

//		a.breed = "";   -> animal does not have this attribute

		// behaviors
		a.eat();
		a.sleep();
		a.displayInfo();
//		a.bark();    -> animal does not have this attribute

		System.out.println("-----------------------");

		Dog d = new Dog();

		// features:
		d.name = "Daisy"; // inherited from the parent class
		d.color = "brown"; // inherited from the parent class
		d.age = 2; // inherited from the parent class
		d.weigth = 20; // inherited from the parent class

		d.breed = "Golden";

		// behaviors -> inherited from the parent class (Animal)
		d.eat();
		d.sleep();
		d.displayInfo();

		// behavior of the child
		d.bark();

		System.out.println("-----------------------");

		Cat c = new Cat();

		// all the features are inherited
		c.name = "Fluffy";
		c.color = "Brown";
		c.age = 2;
		c.weigth = 10;

		// cannot access any dog features or behaviors
		// c.breed ="";

		// all these behaviors are inherited
		c.eat();
		c.sleep();
		c.displayInfo();

		// cannot inherit anything from Dog
//		c.bark();

		c.meow(); // coming from the child class (Cat)
		
		System.out.println("-----------------------");

		Puppy p = new Puppy();
		
		p.age = 1;// all features and behaviors from the Animal
		p.breed = "Husky";// everything from the Dog class
		p.hasTrainer = true;// everything that exists on the Puppy
	}

}
