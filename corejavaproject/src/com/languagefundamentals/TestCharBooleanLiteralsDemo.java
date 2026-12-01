package com.languagefundamentals;

//ASCII values : 65 to 90 --> A-Z 
//ASCII values : 97 to 122 --> a-z
public class TestCharBooleanLiteralsDemo {

	public static void main(String[] args) {

		String str = "Srikanth";// String Literals// SCP Area : String Constant Pool
		String str1 = new String("Srikanth");// Heap Area

//		null Literals 
		String s1 = null;
		Integer i1 = null;
		Dog d = null;

		// boolean Literals
		boolean isHostelFoodTasty = true;

		if (isHostelFoodTasty) {
			System.out.println("Everyone will be Health !! No leaves from the Students ");
		} else {
			System.out.println("Most of the STudents are not Healthy & taking more leaves ");
		}

		// SIngle Quote characters
		char c1 = 'A';

		// ASCII values
		char c2 = 65;
		char c3 = 100;

		// Unicode Hexa Values
		char c4 = '\u1a2b';
		char c5 = '\u0040';

		System.out.println(c1);// A
		System.out.println(c2);// A
		System.out.println(c3);// d
		System.out.println(c4);
		System.out.println(c5);

	}

}
