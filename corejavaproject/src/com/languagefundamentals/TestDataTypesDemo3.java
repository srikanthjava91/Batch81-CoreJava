package com.languagefundamentals;

class Student1 {
	int id;
	String name;
	int age;
	Address address;
}

class Address {
	int flat;
	String plot;
	String street;
	String city;
	String state;
	int pincode;

}

//Driver class 
public class TestDataTypesDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Student1 s1 = new Student1();
		s1.id = 12;
		s1.name = "Srikanth";
		s1.age = 22;
		s1.address = new Address();

		s1.address.flat = 123;
		s1.address.plot = "LIG";
		s1.address.street = "KPHB";
		s1.address.city = "Hyderabad";
		s1.address.state = "TG";
		s1.address.pincode = 500090;

		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.age);
		System.out.println(s1.address);

		System.out.println(s1.address.flat);
		System.out.println(s1.address.plot);
		System.out.println(s1.address.city);
		System.out.println(s1.address.street);
		System.out.println(s1.address.state);
		System.out.println(s1.address.pincode);

	}
}
