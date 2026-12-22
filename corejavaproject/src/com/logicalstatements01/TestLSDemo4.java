package com.logicalstatements01;

import java.util.Scanner;

/// Write a POC related to Matrimonial Conditional Checking ..? IDi kevalam
/// Kalpitham Evrnni udenishinchidi kadu
/// 
public class TestLSDemo4 {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Matrimonial Website ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Full name :  ");
		String name = sc.nextLine();
		System.out.println("Nice to meet you mr/ms " + name);

		System.out.println("Enter your Assets info & enter your salary ");

		double assetsCost = sc.nextDouble();
		double salary = sc.nextDouble();

		if (assetsCost >= 50000000.00 || salary >= 2500000.00) {
			System.out.println("Okay !! Lets Continue the Discussions !!");

			System.out.println("Enter your age : ");
			int age = sc.nextInt();
			if (age >= 25 && age <= 29) {
				System.out.println("Good to go ");

				System.out.println("Enter your Height & Weight ");

				float height = sc.nextFloat();
				double weight = sc.nextDouble();

				if ((height >= 5.3 && height <= 6.1) && (weight >= 65 && weight <= 72)) {
					System.out.println("Okay nice to know ... Lets continue with more Discussion ");

					System.out.println("DO you smoke  ..? ");
					boolean smokingHabbits = sc.nextBoolean();

					System.out.println("DO you Drink  ..? ");
					boolean drinkingHadbbits = sc.nextBoolean();

					if (!(smokingHabbits && drinkingHadbbits)) {
						System.out.println("Great to know !!! ");

						System.out.println("DO you have SIblings ..? ");
						boolean sibStatus = sc.nextBoolean();

						if (!sibStatus) {
							System.out.println("Thank God  !! Happy to listen ");
							System.out.println("We will get back to you soon !!");
						} else {
							System.out.println("OMG");
						}

					} else {
						System.out.println("miku jeevitham lo marriage avvadu !");
					}

				}

			} else {
				System.out.println("Your profile is not matched with our profile !");
			}

		} else {
			System.out.println("Babu pakkai velli aduko !! ");
		}

	}

}
