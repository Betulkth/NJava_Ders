package com.neotech.lesson26_InterfaceandEncapsulation;

public class ShapeTest {

	public static void main(String[] args) {
		
		
		Circle c1 = new Circle();
		
		Shape s1 = new Circle();
		
		Square s2 = new Square();
		
		Shape s3 = new Square();
		
		
		Shape [] shp = {c1, s1, s2, s3};
		
		for(Shape el : shp) {
			el.calculateArea(10);
			el.calculatePerimeter(10);
		}
		
		
		
		
		
		
		
		
		

	}

}
