package com.neotech.lesson30_Map;

import java.util.HashMap;

public class Task {

	public static void main(String[] args) {
	
		HashMap<Integer, String> building = new HashMap<>();
		
		building.put(1, "Google");
		building.put(2, "Apple");
		building.put(3, "Neotech");
		building.put(4, "Dell");
		building.put(5, "HP");
		building.put(6, "Microsoft");
		building.put(5, "Samsung");  //update
		building.put(7, "Neotech"); //new pair (even though the value is the same)
		
		System.out.println(building);
		
//		- Check how many entries you have?
		System.out.println(building.size());
		
//		- Update company on a 4th floor
		building.replace(5, "Microsoft");
		// we can use put too
		building.put(5, "Microsoft");

//		- Remove company on the 3th floor
		building.remove(3);
		
		System.out.println("----------------------");
		//what happens if I say this: 
				building.remove(10);
				
				System.out.println(building);
				
				System.out.println(building.replace(5, "Apple"));
				
				System.out.println(building);
				
				//how would I make sure to replace
				
				if(building.containsKey(6))
				{
					building.replace(6, "NVidia");
				}
				else
				{
					System.out.println("Nothing to replace!");
				}
				
				System.out.println(building);
	
		HashMap<String, String> build = new HashMap<>();
		build.put("One", "Google");
		build.put("Two", "Apple");
		
		System.out.println(build);
		
		
	}

}
