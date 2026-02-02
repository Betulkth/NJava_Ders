package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class FlowerTest {

	public static void main(String[] args) {
		
//		Rose rose = new Rose("gul");
//		Flower f1 = new Rose("gul");   up-cast
//		
//		Lavander lavend = new Lavander("lavanta");
//		Flower f2 = new Lavander("lavanta"); up-cast
//		
//		Sunflower sunfl = new Sunflower("aycicegi");
//		Flower f3 = new Sunflower("aycicegi"); up-cast
		
//		Flower[] flo = {new Rose("gul"), new Lavander("lavanta"), new Sunflower("aycicegi")  };
//      Flower[] flo = {f1, f2, f3};
		
		
	System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");	
		
		Flower[] flowerArray = {new Rose("gul"), new Lavander("lavanta"), new Sunflower("aycicegi")};
		
//		flowerArray[3] = new Rose("gul2");   -> it is not dynamic. 3 nesneden fazla olusturamayiz.
		
		
		// Arrays are fixed sized objects
		
		
		ArrayList<Flower> flowerList = new ArrayList<>();
		
	flowerList.add(new Rose("gul"));
	flowerList.add(new Lavander("lavanta"));
	flowerList.add(new Sunflower("Aycicegi"));
	
	
		
		// can I do this?
		flowerList.add(flowerArray[0]);
		
		// iterate over the Flower List
		
		
		for(Flower el : flowerList) {
			el.bloom();
		}
		
		Iterator <Flower> it = flowerList.iterator();
		
		while(it.hasNext()) {
			
			Flower f = it.next();
			System.out.print(f + " ");
			f.bloom();
		}
		
		//it.next().bloom();
		
		
		
		
		
		
		
		
		
	}

}
