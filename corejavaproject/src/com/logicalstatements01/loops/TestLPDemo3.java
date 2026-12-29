package com.logicalstatements01.loops;

//// Q) WAP to print even number from 0 to 100 ..? 0 to 100 a-z -->
/// ASCII boolean
public class TestLPDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		// i = i + 2
		for (int i = 0; i <= 10; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println(i);// 0 1 2 3
			}
		}

		System.out.println("main method ended ");

	}

}
