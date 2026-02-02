package com.neotech.lesson27;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		/* ArrayList method-fonskiyonlar:
		 * 
		 *  get
		 *  contains
		 *  remove
		 *  clear
		 *  isEmpty() -> t/f
		 *  
		 */
		
		
		
//		ArrayList<int> numbers = new ArrayList<>();
		// we can not use int primitive type in the collection
		
		ArrayList<Integer> numbers = new ArrayList<>();
		
		//auto-boxing
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		
		// Integer num = 5; -> auto boxing
		
		
		       // get Method
		System.out.println("Element at index 2 is: " + numbers.get(2));
		
		
		         // contains?
		System.out.println("Does numbers contain 30? " + numbers.contains(30));
		System.out.println("Does numbers contain 50? " + numbers.contains(50));
		System.out.println(numbers);
		
		
		          // remove Method
		numbers.remove(0);  // remove element at index 0 ->  index numarasini yaziyoruz
		System.out.println(numbers);
		
//		numbers.remove(40);  ->wrong
		numbers.remove(new Integer(40));//remove the element 40
		// correct one
		
		
		System.out.println(numbers);
		
		
		// if we have the object we can remove it directly?
		numbers.add(50);
		System.out.println(numbers);
		
		numbers.remove(2);
		System.out.println(numbers);
		
		
		            // clear method
		numbers.clear();
		System.out.println(numbers);
		
		
		System.out.println("-------------------");
		
		Integer el = 50;
		numbers.remove(el);
		System.out.println(numbers);
		
		

	}

}
