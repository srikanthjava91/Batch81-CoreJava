package com.languagefundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;

class Dog {

	String name;

}

public class TestDataTypesDemo2 {

	// Wrapper Object Data Types
//	Auto-Boxing : java 1.5 version 
	Integer i1 = 100;// Primitive can convert to Wrapper Object Data Types.
//	Integer i1 = Integer.valueOf(100);// Before Java 1.5
	int i2 = i1;// Converting Wrapper Object Data Type value to Primitive Data Type :
				// Auto-Unboxing
//	int i2 = i1.intValue();//Before Java 1.5 version 

//	-128 to 127 --> 
//	Wrapper Objects can Store it in same memory if the Range is -128 to 127 will consider as Wrapper cache.
//	If it is more than that, it creates a new memory address.
//	So, i3 & i4 is using same memory 
//	i5 & i6 are using Different memory.
//	Note : == operator will check only addresses on the Objects.
//		   == operator will check values when the data is primitive.
	
	Integer i3 = 100;
	Integer i4 = 100;
	
	Integer i5 = 200;
	Integer i6 = 200;

	Character c1 = 'C';
	Boolean b1 = true;

	// Pre-Defibned Normal Object Data Types
	String s1 = "Java";// String Literals
	String s2 = new String("Vcube");// String Object

//	StringBuffer sb = "Java";//Type mismatch: cannot convert from String to StringBuffer
	StringBuffer sb = new StringBuffer("Hello Java");
	StringBuilder sb1 = new StringBuilder("Good Morning!!");;

//	BigInteger bi = 100;//Type mismatch: cannot convert from int to BigInteger

	String s3 = new String();

	BigInteger bi1 = new BigInteger("1006545686567585787576587755776578575865675765765875");
	BigInteger bi2 = new BigInteger("1006545686567585787576587755776578575865675765765875");

	BigDecimal bd1 = new BigDecimal("1564564758235533463443343344634.6456456578676845457565645647");
	BigDecimal bd2 = new BigDecimal("1564564758235533463443343344634.6456456578676845457565645647");
//	BigDecimal bd2 = new BigDecimal("200");

//	Dog d = "Puppy";//Type mismatch: cannot convert from String to Dog
	Dog d = new Dog();

	public static void main(String[] args) {
		System.out.println("main method started ");

		TestDataTypesDemo2 t1 = new TestDataTypesDemo2();

		System.out.println(t1.i3 == t1.i4);
		System.out.println(t1.i5 == t1.i6);

		System.out.println("Integer vlaue : " + t1.i1);// null
		System.out.println("Integer vlaue : " + t1.i2);// null

		System.out.println("Character vlaue : " + t1.c1);// null
		System.out.println("Boolean vlaue : " + t1.b1);// false null

		System.out.println("String vlaue : " + t1.s1);// null
		System.out.println("String vlaue : " + t1.s2);// null

		System.out.println("StrinBuffer vlaue : " + t1.sb);// null
		System.out.println("StringBuilder vlaue : " + t1.sb1);// null

		System.out.println("BigInteger vlaue : " + t1.bi1);// null
		System.out.println("BigInteger vlaue : " + t1.bi2);// null

//		The operator + is undefined for the argument type(s) 
//		java.math.BigInteger,
//		java.math.BigInteger
//		System.out.println(t1.bi1 + t1.bi2);//

		System.out.println(t1.bi1.add(t1.bi2));
		System.out.println(t1.bi1.multiply(t1.bi2));

		System.out.println("BigDecimal vlaue : " + t1.bd1);// null
		System.out.println("BigDecimal vlaue : " + t1.bd2);// null
		System.out.println(t1.bd1.multiply(t1.bd2));

		t1.d.name = "Puppy";
		System.out.println("Dog : " + t1.d.name);// null
	}

}
