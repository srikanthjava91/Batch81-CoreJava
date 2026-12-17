package com.opeators;

//Logical Operators --> The Resulted values is boolean --> either true or false
//Logical and --> && 
//Logical or --> || 
//logical not -->  ! 

public class TestLogicalOpDemo1 {

	public static void main(String[] args) {
		System.out.println("main method staretd ");

		int a = 10;
		int b = 20;
		int c = 30;
		System.out.println(true && true);// true
		System.out.println(true && false);// false
		System.out.println(false && true);// false --> RHS is Dead code
		System.out.println(false && false);// false
		
		System.out.println(a++ > a && ++a < ++a);
		System.out.println(a++ > a && ++a < ++a);
		System.out.println("a value : " + a);
		
		
		System.out.println("--------------------------");
		System.out.println(a < b && b < c);// true
		System.out.println(a < b && b > c);// false
		System.out.println(a > b && b < c);// false
		System.out.println(a > b && b > c);// false
		System.out.println("--------------------------");
		System.out.println(true || true);// true
		System.out.println(true || false);// true
		System.out.println(false || true);// true
		System.out.println(false || false);// false
		System.out.println("--------------------------");
		System.out.println(a < b || b < c);// true
		System.out.println(a < b || b > c);// true
		System.out.println(a > b || b < c);// true
		System.out.println(a > b || b > c);// false

		System.out.println(!true);// false

	}
}
