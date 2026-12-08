package com.languagefundamentals.constructors;

//Whenever, A java Program does not contain, any constructors
//then, Java compiler creates a default constructor, which we cannot see.

public class Student {

	int id;
	String name;

	// no-arg constructor
	Student() {
		System.out.println("No-arg consructor called ");
	}

//	parameterized constructor
//	this is a keyword to invoke current class object data members.
	Student(int id, String name) {
		System.out.println("Parameterizedconstructor !!");
		this.id = id;
		this.name = name;
	}

	void main(String[] args) {
		System.out.println("main method started ");

		///		The below Object is created with the help of default constructor, when there is no any other constructors.
		////	The below Object is created with the help of no-arg constructor, if the class contains no-argumented constructor.

		Student s1 = new Student();
		s1.id = 101;
		s1.name = "Rahul";
		s1.studentInfo();

		///Whenever we want to assign the values, while creating an object then will use 
		///parameterized constructor.
		Student s2 = new Student(102, "Rohit");
		s2.studentInfo();

		System.out.println("main method ended");

	}

	void studentInfo() {
		System.out.println("Student ID : " + id);
		System.out.println("Student Name  : " + name);
		System.out.println("********************************");
	}
}
