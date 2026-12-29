package com.logicalstatements01;

import java.util.Scanner;

//WAP to print Grades based on the marks ..?
public class TestLSDemo10 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your marks : ");
		int marksP = sc.nextInt();

		String grade = switch (marksP / 10) {

		case 10, 9 -> {
			System.out.println("Excellent !!");
			yield "Grade A";
		}

		case 8 -> {
			System.out.println("Good ");
			yield "Grade B";
		}

		case 6, 7 -> {
			System.out.println("Average ");
			yield "Grade c";
		}

		case 4, 5 -> {
			System.out.println("Below Average ");
			yield "Grade D";
		}

		default -> "Failed";
		};

		System.out.println("Garde is : " + grade);

	}
}
