package com.languagefundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;

class Dog{
	
}

public class TestDataTypesDemo2 {

	Integer i1;
	Character c1;
	Boolean b1;

	String s1;
	StringBuffer sb;
	StringBuilder sb1;

	BigInteger bi;
	BigDecimal bd;
	Dog d;

	public static void main(String[] args) {
		System.out.println("main method started ");
		
		TestDataTypesDemo2 t1 = new TestDataTypesDemo2();
		System.out.println("Integer vlaue : " + t1.i1);//0 null
		System.out.println("Character vlaue : " + t1.c1);// null
		System.out.println("Boolean vlaue : " + t1.b1);//false null
		
		System.out.println("String vlaue : " + t1.s1);//null
		System.out.println("StrinBuffer vlaue : " + t1.sb);//null
		System.out.println("StringBuilder vlaue : " + t1.sb1);//null
		
		System.out.println("BigInteger vlaue : " + t1.bi);//0 null
		System.out.println("BigDecimal vlaue : " + t1.bd);//0.0 null
		System.out.println("Dog vlaue : " + t1.d);//null
	}

}
