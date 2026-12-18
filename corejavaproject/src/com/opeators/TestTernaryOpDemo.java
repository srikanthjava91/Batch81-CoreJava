package com.opeators;

///Ternary Operators 
/// ? : 
///Ternary Operators working like conditional Operators in SIngle line.
///So Whenever we want to check any conditions in a single line 
///better to go for Ternary Operators for better readability.
///syntax : 
///Data_Type variable =(condition)?value1:value2;
///If the condition true value1 will execute false means value2 will execute 
///
public class TestTernaryOpDemo {

	public static void main(String[] args) {

		int x = 10;
		int y = 20;
		int max = (x > y) ? x : y;
		System.out.println("max value is : " + max);

		int age = 16;
		String status = (age >= 18) ? "You are Eligible for Voting" : "You are Not ELigible for vote";
		System.out.println("status is : " + status);
		
		int a = 100;
		int b = 200;
		int c = 300;
		
		int max1 = (a>b)
				?(a>c?a:c)
				:(b>c?b:c);
		System.out.println("Max1 : " + max1);

	}

}
