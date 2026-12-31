package com.logicalstatements01.loops;

import java.util.Scanner;

/// Fibbonacci Series : 0 1 1 2 3 5 8 13 21 34
public class FibonacciSeriesUsingForLoop {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("How many values you want to print ..?");
		int n = sc.nextInt();

		int n1 = 0;
		int n2 = 1;

		System.out.print(n1 + " " + n2);

		for (int i = 1; i <= n-2; i++) {
			int n3 = n1 + n2;
			System.out.print(" " + n3);//1 2 3 5
			n1 = n2;//1 1 2
			n2 = n3;//1 2 3 

		}

		System.out.println("main method ended ");
	}
}
