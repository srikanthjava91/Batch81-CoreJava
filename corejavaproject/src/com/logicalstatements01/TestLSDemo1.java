package com.logicalstatements01;

import java.util.Scanner;

public class TestLSDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");// 16
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("Congratulations !");
			System.out.println("You are Eligible for Voting !!");
		} else {
			System.out.println("Babu chitti niku inka time undi ra !!");
			System.out.println("Better luck next time !");
		}

		System.out.println("main method ended ");

	}

}
