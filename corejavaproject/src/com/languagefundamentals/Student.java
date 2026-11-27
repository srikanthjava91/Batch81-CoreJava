package com.languagefundamentals;

import java.lang.*;
import java.util.*;

//13 

interface In1 {

}

enum Test {

}

//Floating-point expressions are always strictly evaluated from source level 17. 
//Keyword 'strictfp' is not required.
public strictfp class Student {

	int roll_number;
	String student_name;
	double fee$;
//	var a = 100;//'var' is not allowed here

	{
		var a = 10;
	}

	int add() {
		return 10 + 20;
//	 System.out.println();//Unreachable code
	}

	public static void main(String[] args) {
		System.out.println("main method started !!");

		var a = 100;
		var name = "Srikanth";
		var weight = 75.5;

		Integer i = 10;
		System.out.println(i instanceof Object);

		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> al = new ArrayList<>();

		Student s = new Student();
		System.out.println(s.roll_number);// 0
		System.out.println(s.student_name);// null
		System.out.println(s.fee$);// 0.0
	}

}
