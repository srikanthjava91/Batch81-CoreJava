package com.javaintro;

//WAP to Represent only Indian Cricket Team ..?
//Static Variables vs instance variable 
//Method Area vs Heap Area 
public class Cricketer {

//	static variable - Declaration 
	static int country_id;
	static String country_name;

//	instance variable - Declaration (non-static)
	int jersey_number = 1;
	String cricketer_name = "Unknown";

	public static void main(String[] args) {
		System.out.println("Welcome to Indian Cricket Team !!");

//		Initialization 
		country_id = 91;
		country_name = "india";

//		If we want to access instance data, We must need to create Object. 

//		Object Creation : 
//		LHS : Cricketer is a class name & msd is the Object Reference variable.
//		RHS : (Object) new is the java keyword to create Object by using Constructor calling.
//		Cricketer() is consider as Constructor calling.
		Cricketer msd = new Cricketer();

		msd.jersey_number = 7;
		msd.cricketer_name = "Mahendra Singh Dhoni";

//		Representation of Static Data 
//		static Data can access directly or By using class name without creating Object 
		System.out.println("Country ID : " + country_id);// 0 --> 91
		System.out.println("Country Name  :" + country_name);// null --> India
		System.out.println("Jersey Number : " + msd.jersey_number);
		System.out.println("Cricketer Name : " + msd.cricketer_name);

		System.out.println("****************Object 2 info ************************** ");
		Cricketer vk = new Cricketer();
		vk.jersey_number = 18;
		vk.cricketer_name = "Virat Kohli";

		System.out.println("Country ID : " + country_id); // 91
		System.out.println("Country Name  :" + country_name);// India
		System.out.println("Jersey Number : " + vk.jersey_number);// 0
		System.out.println("Cricketer Name : " + vk.cricketer_name);// null

		System.out.println("****************Object 3 info ************************** ");
		Cricketer rs = new Cricketer();
		rs.jersey_number = 45;
		rs.cricketer_name = "Rohit Sharma";

		System.out.println("Country ID : " + country_id); // 91
		System.out.println("Country Name  :" + country_name);// India
		System.out.println("Jersey Number : " + rs.jersey_number);// 0
		System.out.println("Cricketer Name : " + rs.cricketer_name);// null

		System.out.println("****************Object 4 info ************************** ");
		Cricketer kl = new Cricketer();

//		Re-assiging the data 
//		static data can change and re-assiging with below data.
//		static is not a final.
		country_id = 92;
		country_name = "Bharath";
		kl.jersey_number = 1;
		kl.cricketer_name = "K Lokesh Rahul";

		System.out.println("Country ID : " + kl.country_id);// 92
		System.out.println("Country Name  :" + kl.country_name);// Bharath
		System.out.println("Jersey Number : " + kl.jersey_number);
		System.out.println("Cricketer Name : " + kl.cricketer_name);

		System.out.println("****************Object 5 info ************************** ");
		Cricketer jaddu = new Cricketer();
		jaddu.jersey_number = 8;
		jaddu.cricketer_name = "Ravindra Jadeja";

		System.out.println("Country ID : " + Cricketer.country_id);
		System.out.println("Country Name  :" + Cricketer.country_name);
		System.out.println("Jersey Number : " + jaddu.jersey_number);
		System.out.println("Cricketer Name : " + jaddu.cricketer_name);

//		Representation of instance Data
//		We cannot Access instance data directly in static area, Where main method is static.
//		CE : Cannot make a static reference to the non-static field jersey_number
//		System.out.println(jersey_number);
//		CE : Cannot make a static reference to the non-static field cricketer_name
//		System.out.println(cricketer_name);

		System.out.println("****************Object 6 info ************************** ");
		Cricketer sri = new Cricketer();
		sri.jersey_number = 9;
		sri.cricketer_name = "Srikanth";
		System.out.println("Country ID : " + Cricketer.country_id);
		System.out.println("Country Name  :" + Cricketer.country_name);
		System.out.println("Jersey Number : " + sri.jersey_number);
		System.out.println("Cricketer Name : " + sri.cricketer_name);

	}

}
