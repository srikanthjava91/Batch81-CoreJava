package com.opeators;

///Shift operators : 
///Left Shift - << 
///Right Shift - >>> or >>
public class TestShiftOpDemo {

	public static void main(String[] args) {

		int a = 89;
		int b = 3;

		System.out.println(a << b);// Left Shift Operator --> 276 --> 712
		System.out.println(a >> b);// Right Shift Operator --> 11
		System.out.println(a >>> b);// Right Shift Operator with unSigned --> 11
	}
}
