package com.logicalstatements01;

import java.util.Scanner;

//WA POC Related to Restaurant Management using switch cases
public class TestLSDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("Welcome to Vcube Restaurant !!");
		Scanner sc = new Scanner(System.in);
		String yn = "";

		double total_bill = 0;

		do {
			System.out.println("Enter a category ");
			String catg = sc.next();

			switch (catg) {

			case "veg" -> {
				String vyn = "";
				double vegTotalBill = 0;

				do {
					System.out.println("Enter a veg Item : ");
					String item = sc.next();

					switch (item) {

					case "vb" -> {
						double vbprice = 500.00;
						System.out.println("Veg Biriyani : " + vbprice);
						vegTotalBill = vegTotalBill + vbprice;
					}

					case "pb" -> {
						double pbPrice = 600.00;
						System.out.println("Paneer Biriyani : " + pbPrice);
						vegTotalBill = vegTotalBill + pbPrice;
					}

					case "mb" -> {
						double mbPrice = 450.00;
						System.out.println("Mushroom Biriyani : " + mbPrice);
						vegTotalBill = vegTotalBill + mbPrice;
					}

					case "cb" -> {
						double cbPrice = 350.00;
						System.out.println("Cashew Biriyani : " + cbPrice);
						vegTotalBill = vegTotalBill + cbPrice;
					}

					case "sb" -> {
						double sbPrice = 400.00;
						System.out.println("Special Veg Biriyani : " + sbPrice);
						vegTotalBill = vegTotalBill + sbPrice;
					}

					case "gb" -> {
						double gbPrice = 300.00;
						System.out.println("Gobi Biriyani : " + gbPrice);
						vegTotalBill = vegTotalBill + gbPrice;
					}

					case "pbm" -> {
						double pbmPrice = 550.00;
						System.out.println("Paneer Butter Masala Biriyani : " + pbmPrice);
						vegTotalBill = vegTotalBill + pbmPrice;
					}

					default -> System.out.println("Entered item is not available !!");

					}

					System.out.println("Do you want to continue with Veg Items? click Y for Yes N for No ..?");
					vyn = sc.next();

				} while (vyn.equalsIgnoreCase("y"));
				System.out.println("Total Veg Price : " + vegTotalBill);
				total_bill = total_bill + vegTotalBill;
				System.out.println("**********************************************");
				System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
				yn = sc.next();

			}

			case "non-veg" -> {
				String nvyn = "";
				double non_vegTotalBill = 0;

				do {
					System.out.println("Enter a Non-veg Item : ");
					String item = sc.next();

					switch (item) {

					case "chb" -> {
						double chbBiriyaniPrice = 700.00;
						System.out.println("Chicken Biriyani : "+  chbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + chbBiriyaniPrice;

					}

					case "mb" -> {
						double mbBiriyaniPrice = 650.00;
						System.out.println("Mutton Biriyani : " + mbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + mbBiriyaniPrice;
					}

					case "fb" -> {
						double fbBiriyaniPrice = 500.00;
						System.out.println("Fish Biriyani : " + fbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + fbBiriyaniPrice;
					}

					case "pwb" -> {
						double pwbBiriyaniPrice = 550.00;
						System.out.println("Prawns Biriyani : " +pwbBiriyaniPrice );
						non_vegTotalBill = non_vegTotalBill + pwbBiriyaniPrice;
					}

					case "egb" -> {
						double egbBiriyaniPrice = 300.00;
						System.out.println("Egg Biriyani : " + egbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + egbBiriyaniPrice;
					}

					case "tcb" -> {
						double tcbBiriyaniPrice = 600.00;
						System.out.println("Tandoori Chicken Biriyani : " + tcbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + tcbBiriyaniPrice;
					}

					default -> System.out.println("Entered Non-veg item is not available : ");

					}

					System.out.println("Do you want to continue with Non-veg Items? click Y for Yes N for No ");
					nvyn = sc.next();

				} while (nvyn.equalsIgnoreCase("y"));

				System.out.println("Total Non veg Bill : " + non_vegTotalBill);
				System.out.println("**********************************************");
				total_bill = total_bill + non_vegTotalBill;
				System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
				yn = sc.next();
			}
			
			default -> System.out.println("Entered category is not available  !!");
			}

		} while (yn.equalsIgnoreCase("y"));

		System.out.println("Your Totale Bill is : " + total_bill);

	}

}
