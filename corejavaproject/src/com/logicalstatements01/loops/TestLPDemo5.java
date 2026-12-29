package com.logicalstatements01.loops;

import java.util.Scanner;

//// Q) WAP to print sum of all numbers from 0 to 100..?
public class TestLPDemo5 {

	int sumOfGivenNumber(int s, int e) {
		int sum = 0;
		for (int i = s; i <= e; i++) {
			sum = sum + i;
		}
		return sum;
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a start number : ");
		int start = sc.nextInt();

		System.out.println("Enter a end number : ");
		int end = sc.nextInt();

		int sum = sumOfGivenNumber(start, end);

		System.out.println("Sum of all Given numbers is : " + sum);

	}

}
