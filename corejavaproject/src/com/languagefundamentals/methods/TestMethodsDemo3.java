package com.languagefundamentals.methods;

import java.util.Scanner;

//ii) No return type + With Parameters 
//WAP to print your information and read the data from the Console.
public class TestMethodsDemo3 {

	void main(String[] args) {
		System.out.println("main method started ");

		/// The below object is helping to read the data from the console by using
		/// pre-defined methods.
		Scanner sc = new Scanner(System.in);

		/// Reading the age
		System.out.println("Enter your age : ");
		int age = sc.nextInt();

		/// Reading the Firt Name & Last Name data from the console
		System.out.println("Enter your First name : ");
		sc.nextLine();
		String fn = sc.nextLine();
		System.out.println("Enter your last name : ");
		String ln = sc.next();

		System.out.println("Enter your Height : ");
		float height = sc.nextFloat();

		System.out.println("Enter your weight :");
		double weight = sc.nextDouble();

		System.out.println("Enter your Gender ");
		char gen = sc.next().charAt(0);// Method Chaining
		genderInfo(gen);

		/// Calling the method by passing fn ln value
		getFullName(fn, ln);

		/// Calling the getAge method by passing ag
		getAge(age);

		///calling the height Weight info method
		heightAndWeightInfo(height, weight);

		System.out.println("main method ended ");

	}

	void genderInfo(char c) {
		System.out.println("Gender details : " + c);
	}

	void heightAndWeightInfo(float h, double w) {
		System.out.println("My Height is : " + h);
		System.out.println("My Weight is : " + w);
	}

	void getAge(int age) {
		System.out.println("My Age is : " + age);
	}

	void getFullName(String fname, String lname) {
		String fullname = fname + " " + lname;
		System.out.println("MY Full name is: " + fullname);
	}

}
