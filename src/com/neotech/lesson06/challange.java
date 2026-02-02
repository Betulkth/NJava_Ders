package com.neotech.lesson06;

import java.util.Scanner;

public class challange {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.println("Please enter 3 state:");
		String state1 = input.next();
		System.out.println("Please enter second state");
		String state2 = input.next();
//		System.out.println("Please enter last state");
//		String state3 = input.next();
		boolean ocean = input.nextBoolean();

		if (state1 == "California") {
			System.out.println("The state is " + state1);
			if (ocean) {
				System.out.println(state1 + " has really good ocean!");
			} else {
				System.out.println("No ocean in califoria");
			}

		} else if (state2 == "New mexico") {
			System.out.println("The state is " + state2);
		} else {
			System.out.println("The state is not California");
		}

	}
}
