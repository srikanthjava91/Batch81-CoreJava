package com.javaintro;

public class TestDemo2 {
	static int a;

	// static block
	static {
		System.out.println("Good Morning Have a nice day - 1!!");
		System.out.println("Good Morning Have a nice day - 2!!");
		System.out.println("Good Morning Have a nice day - 3!!");
		System.out.println("A values is : " + a);
	}

	public static void main(String[] args) {
		System.out.println("main methods started ");
	}

	// static block
	static {
		System.out.println("Good Morning Have a nice day - 4!!");
		System.out.println("Good Morning Have a nice day - 5!!");
		System.out.println("Good Morning Have a nice day - 6!!");
	}
}
