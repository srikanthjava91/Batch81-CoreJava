package com.logicalstatements01;

import java.util.Scanner;

public class TestLSDemo11 {

	static String dayInfo(int day) {

		String dayInfo = switch (day) {

		case 1 -> {
			yield "Sunday";
		}
		case 2 -> "Monday";
		case 3 -> "Tuesday";
		case 4 -> "Wednesday";
		case 5 -> "Thursday";
		case 6 -> "Friday";
		case 7 -> "Saturday";
		default -> "Inavlid day";

		};

		return dayInfo;

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Day : ");
		int day = sc.nextInt();
		String dayInfo = dayInfo(day);
		System.out.println("Day Info : " + dayInfo);
	}

}
