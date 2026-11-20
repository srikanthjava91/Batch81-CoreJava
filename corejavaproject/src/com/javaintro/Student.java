package com.javaintro;

public class Student {

	// static variables or data
	static String college_name = "Vcube";
	static int collge_id = 123;

	// instance variables or data
	int roll_number;
	String student_name;

	public static void main(String[] args) {

//		JVM will not provide default values for local variable.
//		local variables are consider as Temporary variables.
//		We must need to initialize.

		// local Data
		int a = 100;
//		CE : The local variable a may not have been initialized
		System.out.println(a);

//		Whenever we have same as static data in local
//		If we access directly, local variables get the highest priority to execute.
//		Still, If we want to aces class level data, we need to access through class name.
//		CE :Illegal modifier for parameter college_name When we use static; 
//		only final is permitted
//		The only applicable modifier for local variable is final.
//		All local variables are storing inside the Stack ARea.

		String college_name = "VSS";
		int collge_id = 555;

		Student rk = new Student();
		rk.roll_number = 1;
		rk.student_name = "Rakesh";
		System.out.println("College Name : " + college_name);
		System.out.println("College ID : " + collge_id);

		System.out.println("College Name : " + Student.college_name);
		System.out.println("College ID : " + Student.collge_id);
		System.out.println("Rolle Number :" + rk.roll_number);
		System.out.println("STudent Name : " + rk.student_name);
		
//		W: The static field Student.college_name should be accessed in a static way(by using class name)
		System.out.println("College Name : " + rk.college_name);
		System.out.println("College ID : " + rk.collge_id);
		
		Student vr = null;
		System.out.println(vr.college_name);//Vcube 
		System.out.println(vr.collge_id);//123
		
		System.out.println(vr.roll_number);//NPE : NullPointerException : null dot any Operation is NPE
		System.out.println(vr.student_name);//
		

	}
}
