package com.languagefundamentals.methods;

import java.util.Scanner;

//ii) No return type + With Parameters 
public class BankAccount {

	double balance = 10000.00;

	void main(String[] args) {
		System.out.println("Welcome to Vcube Bank !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter How much amount you want deposit : ");
		double amount = sc.nextDouble();

		// calling the deposit method
		deposit(amount);

		System.out.println("Enter How much amount you want to withdraw : ");
		double wAmount = sc.nextDouble();
		// calling withdraw method
		withdraw(wAmount);

	}

	void deposit(double amount) {

		if (amount > 0) {
			balance = balance + amount;
		} else {
			System.err.println("Entered Invalid amount");
		}

		checkBalance();
	}

	void withdraw(double amount) {

		if (amount < balance) {
			balance = balance - amount;
		} else {
			System.err.println("Insufficient balance to withdraw !! please re-try with less amount");
		}
		checkBalance();

	}

	void checkBalance() {
		System.out.println("The current balance is : " + balance);
	}

}
