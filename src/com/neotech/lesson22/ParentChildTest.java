package com.neotech.lesson22;

public class ParentChildTest {

	public static void main(String[] args) {
		
		
		Child c = new Child();
		c.display();
		c.sayHello();
		
		
		// which method is that calling?
		c.hello();  // -> method in the child class

	}

}
