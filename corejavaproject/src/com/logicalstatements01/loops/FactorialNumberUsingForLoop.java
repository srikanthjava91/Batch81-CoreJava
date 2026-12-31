package com.logicalstatements01.loops;

import java.util.Scanner;

/// Q) WAP to print factorial of given number using for loop ..? 
/// input : 5 
/// logic : 5*4*3*2*1 
/// output : 120
public class FactorialNumberUsingForLoop {

	public static void main(String[] args) {
		System.out.println("main method started ");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number  : ");
		long n = sc.nextLong();
		
		long factorialNumber =fact(n);
		System.out.println("Factorial number for a Given number : " + factorialNumber);
		

	}
	
	static long fact(long n) {
		long f = 1;
		
		for(long i =n;i>=1;i--) {
			f = f * i;
		}
		
		return f;
	}
}
