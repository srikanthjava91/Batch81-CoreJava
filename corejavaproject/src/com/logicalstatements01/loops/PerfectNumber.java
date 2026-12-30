package com.logicalstatements01.loops;

import java.util.Scanner;

/// Q) WAP to find the given number is Perfect number or not..? 
/// input : is a number --> 6 
/// output : is a boolean value --> true or false 
/// Perfect number : A given number which is equal to sum of it's Divisor's excluding itself. 
/// input is : 6 --> 1 2 3 = 6 --> true input is : 24 --> 1 2 3 4 6 8 12 -> 36 -->
/// false input is : 28 --> 1 2 4 7 14 --> 28 --> true 496
public class PerfectNumber {
	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();

		boolean flag = isPerfect(n);

		if (flag) {
			System.out.println("The Given number is Perfect");
		} else {
			System.out.println("The Given number is not perfect !!");
		}
		sc.close();
	}

	boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		
		if (sum == n) {
			status = true;
		}
		return status;
	}
}
