package com.operators;

//Unary Operators : + - ++ -- 
public class TestUnrayOpDemo1 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;

		// ++a or a++ ==> a = a + 1
		// b-- or --b ==> b = b-1
		System.out.println(++a);// Pre-Increment - 11
		System.out.println(a++);// Post-Increment - 11 --> 12
		System.out.println(b--);// Post Decrement - 20 --> 19
		System.out.println(--b);// Pre-Decrement - 18

		System.out.println("A value : " + a);
		System.out.println("B value : " + b);

		System.out.println("************************");
		int x = +5;
		int y = -6;

		System.out.println(x);// 5 --> Unary plus
		System.out.println(y);// -6 --> Unary Minus

	}

}
