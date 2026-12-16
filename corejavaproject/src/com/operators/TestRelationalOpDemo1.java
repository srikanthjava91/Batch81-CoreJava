package com.operators;

//Relational or Comparison Operators 
//--> The resulted values for this operators is boolean like either true or false
// == != < <= > >= 
//If the data is Primitive == Operator checks content of the Primitive data.
//If the data is Object == Operator check addresses of the Object data.
//equals method from String class checks the content of the String.
public class TestRelationalOpDemo1 {

	public static void main(String[] args) {

		String s1 = "Srikanth";//SCP --> 101
		String s2 = "Srikanth";//SCP --> 101
		String s4 = "srikanth";
		System.out.println(s1 == s2);

		String s3 = new String("Srikanth");//Heap Area --> String Object --> 104
		System.out.println(s1 == s3);
		System.out.println(s1.equals(s3));
		System.out.println(s4.equalsIgnoreCase(s3));
		System.out.println("***********************");

		int a = 10;
		int b = 10;
		int c = 20;

		System.out.println(a == b);// true
		System.out.println(a == c);// false

		System.out.println(a != b);// false
		System.out.println(a != c);// true

		System.out.println(a < b);// false
		System.out.println(a <= b);// true

		System.out.println(a > c);// false
		System.out.println(a >= c);// false
		System.out.println(a >= b);// true

	}
}
