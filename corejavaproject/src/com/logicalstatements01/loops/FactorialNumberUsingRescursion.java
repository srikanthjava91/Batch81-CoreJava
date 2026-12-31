package com.logicalstatements01.loops;

import java.util.Scanner;

public class FactorialNumberUsingRescursion {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number  : ");
		int n = sc.nextInt();

		int factorialNumber = fact(n);
		System.out.println("Factorial number for a Given number : " + factorialNumber);

	}

	
	//5
	private static int fact(int n) {

		if (n == 0 || n == 1) {
			return 1;
		}

		///120 
		///5 * fact(4) --> 24 
		///4 * fact(3) --> 6 
		///3 * fact(2) --> 2
		///2 * fact(1) --> 1
		///  
		return n * fact(n - 1);
	}

}
