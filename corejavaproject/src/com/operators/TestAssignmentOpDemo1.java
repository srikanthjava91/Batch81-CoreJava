package com.operators;

//Assignment Operators : = += -= *= /= %=
public class TestAssignmentOpDemo1 {

	public static void main(String[] args) {

		int a = 5;
		System.out.println(a);

//		a = a + 4.5;//Type mismatch: cannot convert from double to int
		a += 4.5;// a = a + 4.5 Double to int : Narrowing
		System.out.println(a);

//		a = a-2.5;
		a -= 2.5;// a = a-2.5;
		System.out.println(a);//

//		a = a * 3.5;
		a *= 3.5;
		System.out.println(a);

//		a = a/2.5;
		a /= 2.5;
		System.out.println(a);

//		a = a%2.5;
		a %= 2.5;// 8 % 2.5
		System.out.println(a);

	}
}
