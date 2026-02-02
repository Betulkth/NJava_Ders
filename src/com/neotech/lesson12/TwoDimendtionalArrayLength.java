package com.neotech.lesson12;

import java.util.Arrays;

public class TwoDimendtionalArrayLength {

	public static void main(String[] args) {
		//
		
		String[] [] months = { // new int [4][5] ama bu sekilde yazinca 4 satir 5 sutundan olusmak zorunda
				// flexible olamiyoruz
				
				{"December", "January", "February"},
				{"March", "April", "May"},
				{"June", "July", "August"},
				{"September", "October", "November"}
		};
		
		// the number of rows in two dimentional array
		
		int rows = months.length;
		System.out.println("rows -> " + rows);
		
		// the number of columns in first row
		
		int lengthOfFirstRow = months[0].length;
		System.out.println("The first row has " + lengthOfFirstRow + " columns" );
		
		// how do i print unknown?
		System.out.println(months[0][3]);
		
		months [0][3] = "Updated unknown";
		System.out.println(Arrays.toString(months[0]));
		
		
		
		
		
		

	}

}
