package com.neotech.lesson12;

public class Homework {

	public static void main(String[] args) {
		/*
		 * 1. Create a 2D array where you will store the following values:
              - Mr, Mrs, Ms, Miss
              -Smith, Jordan, Jackson, Obama. ayda

               After storing values print the following:
               Mrs Smith, Mr Obama, Ms Jackson, Miss Jordan.

              * Be careful because they are mixed.
              
            2. Create a 2D array that first row will contain 4 names and second row will contain grades, all Strings.
              Then you program should print name of the students that has A and B grade
		 */
		
		String [][] titles = {
				{"Mr", "Mrs", "Ms", "Miss"},
				{"Smith", "Jordan", "Jackson", "Obama"}
		};
		
		System.out.println(titles[0][1] + " " + titles[1][0] + ", " +
				           titles[0][1] + " " + titles[1][3] + ", " +
				           titles[0][2] + " " + titles[1][2] + ", " +
				           titles[0][3] + " " + titles[1][1]);
		
		
		
		String [] [] studentGrades = {
				
				{"Betul", "Max", "Zoe", "Madison"},
				{"A", "B", "C", "D", "F"}
		};
		
		
		System.out.println(studentGrades[0][0] + " -> " + studentGrades[1][0] + ", " + 
				           studentGrades[0][3] + " -> " + studentGrades[1][1] + ", " +
				           studentGrades[0][2] + " -> " + studentGrades[1][2] + ", " + 
				           studentGrades[0][1] + " -> " + studentGrades[1][4]);
		
		
		
		//how to get the length in a 2D array String[][]
		
				System.out.println(studentGrades.length); //how many rows we have on the 2d array
				System.out.println(studentGrades[0].length);//how many columns we have on row 0
				
		
		// What if any index chance? we can not do this always manually
				//create a for loop to loop only for one index
				for (int i = 0; i < studentGrades[0].length; i++)
				{
					if(studentGrades[1][i].equals("A") || studentGrades[1][i].equals("B")) //grade is A or B
					{
						System.out.print(studentGrades[0][i] + " " + studentGrades[1][i] +"; ");
					}
				}
		
		
		
		

	}

}
