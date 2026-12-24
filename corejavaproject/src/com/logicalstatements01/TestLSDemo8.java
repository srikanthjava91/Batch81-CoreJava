package com.logicalstatements01;

import java.util.Scanner;

public class TestLSDemo8 {

	public static void main(String[] args) {

		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a day ");
		String day = sc.next().toLowerCase();

		switch (day) {
		case "mon" -> System.out.println("Lazy day to work !!");
		case "tue", "wed", "thu" -> System.out.println("Routine days to work ");
		case "fri" -> System.out.println("Weekend mode started ");
		case "sat", "sun" -> System.out.println("Funday & Holiday !!");
		default -> System.out.println("Enter day is not available !!");
		}
		
		sc.close();
	}
}
