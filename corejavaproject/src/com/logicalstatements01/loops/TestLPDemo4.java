package com.logicalstatements01.loops;

/// Q) WAP to print odd numbers from 100 to 0 ..?
public class TestLPDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		for (long i = 100; i >= 0; --i) {
			if (i % 2 == 1 && i != 0) {
				System.out.println(i);
			}
		}
	}
}
