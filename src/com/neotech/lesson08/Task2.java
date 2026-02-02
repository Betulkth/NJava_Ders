package com.neotech.lesson08;

public class Task2 {

	public static void main(String[] args) {
		
		/*
		 * Create a boolean variable workDay and assign it true create int variable day and
		 * assign it to 1 - As long as it is workDay print "I need a day off" and
		 * increase day. - Once day is 6 print "I do not need a day off any more"
		 */
		
		
		boolean workDay = true;
		int day = 1;
		// 1'den 6'ya kadar ++
		
		
		while(workDay ) {
			if(day < 6) {
				System.out.println("I need a day off");
			} else {
				System.out.println("I don't need a day off anymore!");
				workDay = false;
				
			}
			day++;
		}

		
		// 2nd way
//		boolean workDay = true;
//        int day = 1;
//
//        while (workDay) {
//            System.out.println("Day " + day + ": I need a day off");
//            day++;
//
//            if (day == 6) {
//                System.out.println("Day " + day + ": I do not need a day off anymore");
//                workDay = false;
//            }
//        }
		
		
		
		
		
		
			}
		}
		