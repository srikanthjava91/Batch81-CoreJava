package com.operators;

import java.math.BigInteger;

public class TestUnaryOpDemo2 {

	public static void main(String[] args) {

		int a = 5;
		int b = 6;
		
//		BigInteger bi = new BigInteger("10");

//		System.out.println(bi++);
		System.out.println(++a);// 6
		System.out.println(--a);// 5
		System.out.println(a--);// 5 --> 4
		System.out.println(a++);// 4 --> 5
		System.out.println(++a);// 6
		System.out.println(--a);// 5
		System.out.println(++b);// 7
		System.out.println(++b);// 8

		System.out.println(--b);// 7
		System.out.println(a--);// 5 --> 4
		System.out.println(a++);// 4 --> 5
		System.out.println(--b);// 6
		System.out.println(++b);// 7
		System.out.println(--a);// 4
		System.out.println(--b);// 6
		System.out.println(b--);// 6 --> 5
		System.out.println(a++);// 4 --> 5
		System.out.println(++b);// 6
		System.out.println(++b);// 7

		System.out.println(a + b);// 12

		// 5--> 6 -->5 --> 6 7 --> 8 --> 7
		// 12 --> 5 --> 8 = 25 --> 37
		// a=7 b =7
		System.out.println(a++ + b++ + --a + b-- + a++ + b++);

		System.out.println(b-- + --a + a++ + ++b - a++ - b--);
		//8+5 +5+8 = 26 - 6 = 20 -8 = 12 

		System.out.println("A vlaue : " + a);// 5
		System.out.println("B vlaue : " + b);// 7

	}

}
