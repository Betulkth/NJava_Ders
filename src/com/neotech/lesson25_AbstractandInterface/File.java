package com.neotech.lesson25_AbstractandInterface;

public abstract class File {

	/*
	 * Create a class File that will have the following behaviors: open(), edit(), close()
	 * Edit() and close() are implemented methods while open() is abstract.
	 * 
	 * Create 3 subclasses: JavaFile, WordFile, PdfFile that will provide 
	 * specific implementation of open() behavior. -> override the abstract method
	 */
	
	// implemented means not abstract
	
	public void edit() {
		System.out.println("This is editing method");
	}
	
	public void close() {
		System.out.println("This is closing method");
	}
	
	public abstract void open();
	
	
	
	
}
class JavaFile extends File{
	
	public void open() {
		System.out.println("This is opening method from JavaFile class");
	}
		
	
}
class WordFile extends File {

	@Override
	public void open() {
		System.out.println("This is opening method from WordFile class");

	}

}

class PdfFile extends File {

	@Override
	public void open() {
		System.out.println("This is opening method from PdfFile class");

	}

}
