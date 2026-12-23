package com.logicalstatements01;

import java.util.Scanner;

//Q) WAP to print Cricketer Name & Description based on his Jersey Number..? 
public class TestLSDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey Number : ");
		int jno = sc.nextInt();

		switch (jno) {
		case 3:
			System.out.println("Vaibhav Sooryavansi");
			System.out.println("Wonder kid !!");
			break;
		case 4:
			System.out.println("Abhishek Sharma ");
			System.out.println("Aya-Sher");
			break;
		case 20:
			System.out.println("Axar Patel");
			System.out.println("Bap");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Hitman");
			break;
		case 18:
			System.out.println("Virat Kohli");
			System.out.println("GOAT");
			break;
		default:
			System.out.println("Entered Jersey number is not in Playing 11");

		}

		sc.close();

	}

}
