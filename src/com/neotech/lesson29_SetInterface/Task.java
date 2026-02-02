package com.neotech.lesson29_SetInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Task {

	public static void main(String[] args) {
		
		//Create an arrayList with 6 names. 
				//Have at least 2 duplicates. 
				//How can you remove the duplicates from the ArrayList?
		
		// 1st way:
		
		List <String> list1 = new ArrayList<>();
		
		list1.add("Betul");
		list1.add("Sinem");
		list1.add("Asli");
		list1.add("Max");
		list1.add("Asli");
		list1.add("Sinem");
		
		System.out.println(list1);
		System.out.println();
		
		System.out.println("With LinkedHashSet");
		Set <String> s1 = new LinkedHashSet<>();
		s1.addAll(list1);
		// keep the insertion order
		
		System.out.println(s1);
		
		System.out.println("With HashSet");
		Set <String> s2 = new HashSet<>(list1);
		System.out.println(s2);
		// karisik sira
		
		
		System.out.println("With TreeSet");
		Set <String> s3 = new TreeSet<>();
		s3.addAll(list1);
		System.out.println(s3);
		
		System.out.println();
		// How do I check if an element exist in a set?
		
		System.out.println(list1.contains("Umut"));
		System.out.println();
		
		//get an element at index 3?
				System.out.println(list1.get(3));
				
		// how can I access a specific element of the set?
		
		System.out.println(list1.get(2));
		
		// I can convert it to a list
		
		List<String> list = new ArrayList<>(s3); // s3: treeset
		list.add(1, "Madi");
		
		System.out.println(list);
		
		System.out.println("-----------------");
		// Can I convert the Set to an Array? YES
		
		Object [] arr = s1.toArray();  // s1: LinkedHashSet
		
		System.out.println(Arrays.toString(arr));
		
		System.out.println("-------SORT----------");
		
		Arrays.sort(arr);
		
		System.out.println(Arrays.toString(arr));
		//Arrays is a utility class for dealing with arrays
		
		
		//for collections we have another utility class
				Collections.sort(list);
				System.out.println(list);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
