package com.opeators;

//Bitwise operators : & | ^ ~ 
public class TestBitwiseOpDemo2 {

	public static void main(String[] args) {

		System.out.println(true & true);// true
		System.out.println(true & false);// false
		System.out.println(false & true);// false
		System.out.println(false & false);// false

		System.out.println(85 & 15);// 5
		System.out.println(123 & 31);// 27
		System.out.println(79 & 53);// 5
		System.out.println(45 & 18);// 0

		System.out.println("**************************");

		System.out.println(true | true);// true
		System.out.println(true | false);// true
		System.out.println(false | true);// true
		System.out.println(false | false);// false

		System.out.println(85 | 15);
		System.out.println(123 | 31);
		System.out.println(79 | 53);
		System.out.println(45 | 18);

		System.out.println("**************************");

		System.out.println(true ^ true);// false
		System.out.println(true ^ false);// true
		System.out.println(false ^ true);// true
		System.out.println(false ^ false);// false

//		System.out.println(85 ^ 15);
		System.out.println(123 ^ 31);
//		System.out.println(79 ^ 53);
//		System.out.println(45 ^ 18);

		System.out.println("**************************");
		System.out.println(~10);// -(n+1)

	}
}
