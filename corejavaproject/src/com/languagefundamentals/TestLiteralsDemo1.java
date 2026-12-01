package com.languagefundamentals;

public class TestLiteralsDemo1 {

	public static void main(String[] args) {

		///		a1 & a2 are the Decimal Literals 
///     Decimal Literals base is 10 --> 0 to 9 numbers
///		ex: 789, 123, 9876,63567 		
		int a1 = 123;
		int a2 = 1230;

///		Any numbers starts with zero will consider as Octal Literals.
///    	Octal literals base is 8 --> 0 to 7 numbers 
///     0 1 2 3 ---> 0 +8^2*1 +8^1*2 +8^0*3 = 64 + 16 + 3 = 83 
		int a3 = 0123;
		int a4 = 0345;
		int a5 = 0765;
//		int a6 = 0458;//The literal 0458 of type int is out of range 

		///		Any numbers starts with 0X or 0x will consider as Hexa-Decimal Literals.
///     HexaDecimal Literals base is 16 --> 0 to 9 & a-f/A-F--> a=10 b=11 c=12 d=13 e=14 f=15
///      16^3*1 +16^2*2 +16^1*3 +16^0*10 = 4096 + 512 + 48 + 10 = 4666
		int a6 = 0X123a;
		int a7 = 0x1a2b3c;
		int a8 = 0xbee;
//		int a9 = 0Xbeer;//Syntax error on token "r", delete this token
		int a10 = 0xDAD;
		int a11 = 0x2b2fa4f7;
		
		
///   Any number starts with 0b or 0B will consider as 	Binary Literals.
///   Binary Literals base is 2 --> 0 to 1 
///   1010 --> *2^3*1 +2^2*0 +2^1*1 +2^0*0 = 8 + 2 = 10 
///	

		int a12 = 0B0101001;
		int a13 = 0b1010;
		int a14 = 0b01010101;
		
		
		
		TestLiteralsDemo1 t = new TestLiteralsDemo1();
		System.out.println(t);// 2b2fa4f7
		System.out.println("hashcode : " + t.hashCode());

		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);// 83
		System.out.println(a4);// 83
		System.out.println(a5);// 83
		System.out.println(a3);// 83
		System.out.println(a6);// 83
		System.out.println(a7);// 83
		System.out.println(a8);
		System.out.println(a10);
		System.out.println(a11);
		System.out.println(a12);
		System.out.println(a13);
		System.out.println(a14);
	}
}
