package com.logicalstatements01.loops;

import java.util.Scanner;

/// Divisors are numbers that divide another number without leaving a remainder.
//// Q) WAP to print Factors or Divisors of a Given number ..? Factors : 
/// ex: input 6 --> 1 2 3 6 
/// ex: input 24 --> 1 2 3 4 6 8 12 24 
/// ex: input 28 --> 1 2 4 7 14 28
public class TestLPDemo6 {

	static void findFactors(int n) {

		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.println(i);// 1 2 3 6
			}
		}
		System.out.println(n);
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number to find factors ");
		int n = sc.nextInt();

		findFactors(n);

	}

}
