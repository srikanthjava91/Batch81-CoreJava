package com.logicalstatements01;

import java.util.Scanner;

public class TestLSDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Are you attending classes regularly ..? ");
		boolean areYouAttendingClassesRegularly = sc.nextBoolean();

		System.out.println("Are you attending lab regularly & doing practice everyday 4hrs above..? ");
		boolean areYouAttendingLabAndDoingPracticeRegularly = sc.nextBoolean();

		System.out.println("Are you attending Weekly test ..?");
		boolean areYouAttendingweeklyTestRegularly = sc.nextBoolean();

		System.out.println("Are you attending Mok test ..?");
		boolean areYouAttendingMockRegularly = sc.nextBoolean();
		
		System.out.println("Are you really serious about your job..?");
		boolean areYouSeriousAboutYourJob = sc.nextBoolean();
		
		if(areYouAttendingClassesRegularly && areYouAttendingLabAndDoingPracticeRegularly 
					&& areYouAttendingweeklyTestRegularly &&  areYouAttendingMockRegularly
					&& areYouSeriousAboutYourJob) {
			System.out.println("Job Gaurentee !!");
		}else {
			System.out.println("You are Cheating your parents dirctly wothout mask !!");
		}
		

	}
}
