package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkListDemo {

	public static void main(String[] args) {
		
		ArrayList<String> list1 = new ArrayList<>();
		
		list1.add("Betul");
		list1.add("Sinem");
		list1.add("Asli");
		list1.add(1, "Max");
		
		System.out.println(list1);
		System.out.println("The size of list1 is " + list1.size());
		
		LinkedList<String> list2 = new LinkedList<>();
		
		list2.add("serpil");
		list2.add("mustafa");
		list2.add("zoe");
		list2.add(1, "madi");
		
		// ArrayList' ten farkli 2 ozellik
		list2.addFirst("douggie");
		list2.addLast("nadja");
		
		System.out.println(list2);
		
		// lets iterate over the items of the linked list
		
		for(String item : list2) {
			System.out.print(item + " ");
		}
		
		System.out.println();
		
		for(int i = 0; i< list2.size(); i++) {
			System.out.print(list2.get(i) + " ");
		}
		System.out.println();
		
		Iterator<String> it = list2.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		System.out.println();
		
		
		
		
		
		
		
		
		
		

	}

}
