package com.neotech.lesson27;

import java.util.ArrayList;

public class ArrayListIntro {

	public static void main(String[] args) {
		
		
		// collection framework: data structure
				// for example array store data

				/*
				 * blue ->  interfaces : implements
				 * green ->  classes : extends
				 * 
				 */
		
		// iterable : means can go one by one
		
		int[] numbers = new int[5];
		// [0, 0, 0, 0, 0]
		
		// we set the size, it is fixed, cannot change
		
		
		/* Array'in ArrayListten farki, liste uzunlugunu degistiremiyor olusumuz. ArrayList dinamik 
		 * bir sekilde buyuyup kuculebilirken array de bu soz konusu degildir
		 * 
		 */
		
		// The syntax is:
		// ArrayList<ObjectType> variableName = new ArrayList<>();
		
		ArrayList<String>names = new ArrayList<>();
		//this is a String of ArrayList
		
		/* ArrayList method-fonskiyonlar:
		 * 
		 *  add 
		 *  size
		 *  set
		 *  indexof("Betul")  -> 2
		 *  
		 */
		
		System.out.println(names); // suan bos
		System.out.println("the size is: " + names.size());  
		             // size Methodu

		
		             // add Methodu
		names.add("Betul");
		names.add("Zoe");
		names.add("Madi");
		names.add("Sinem");
//		names.add(3);    -> String ArrayList icine int yazamayiz
		
		
		             // set methodu
		names.add(2, "Asli"); // add-overloading
		
		System.out.println(names);
		System.out.println("the size is: " + names.size());
		
		
		// normal for loop
		for(int i = 0; i < names.size(); i++) {
			System.out.print(names.get(i) + " ");
			//System.out.print(i);  // will not work with arraylist
		}
		
		System.out.println();
		
		System.out.println("Iterator using for each");
		
		for(String name : names) {
			System.out.print(name);
		}
		
		
		
	}

}
