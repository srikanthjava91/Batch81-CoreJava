package com.languagefundamentals;

public class TestFloatingLiteralsDemo1 {

	public static void main(String[] args) {

		float f1 = 10;
		float f2 = 10F;
//		float f3 = 123.5;//CE : Type mismatch: cannot convert from double to float
		float f4 = 123.5F;
		float f5 = 0123;
		float f6 = 0123.5F;
		float f7 = 0123F;

		float f8 = 0x123;
		float f9 = 0x123F;
//		float f10 = 0x123.5F;//Invalid hex literal number
		
//		float f11 = 0b1010F;//Syntax error on token "F", delete this token
//		float f12 = 0x2b2fa4f7.5F;

		System.out.println(f1);// 10.0
		System.out.println(f2);// 10.0
		System.out.println(f4);// 123.5
		System.out.println(f5);
		System.out.println(f6);
		System.out.println(f7);
		System.out.println(f8);
		System.out.println(f9);
//		System.out.println();

	}

}
