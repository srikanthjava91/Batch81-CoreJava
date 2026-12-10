package com.languagefundamentals.constructors;

public class Customer {

	int customerId;
	String customerName;
	int age;
	long phone;

	public Customer(int customerId, String customerName, int age, long phone) {
		System.out.println("Four arg constructor called ");
		this.customerId = customerId;
		this.customerName = customerName;
		this.age = age;
		this.phone = phone;
	}

	public Customer(int customerId, String customerName, int age) {
		this(customerId, customerName, age, 9999999999L);
		System.out.println("Three arg constructor called ");
	}

	public Customer(int customerId, String customerName) {
		this(customerId, customerName, 21);
		System.out.println("Two arg constructor called ");
	}

	public Customer(int customerId) {
		this(customerId, "unknown");
		System.out.println("one arg constructor called ");
	}

	public Customer() {
		this(101);// this of or this method : to call current class constructor
//		this();//Recursive constructor invocation Customer()
		System.out.println("no-arg constructor called ");
	}

	public static void main(String[] args) {

		System.out.println("main method strated ");

		Customer c1 = new Customer();
		c1.customerInfo();

		Customer c2 = new Customer(102);
		c2.customerInfo();
		
		
		Customer c3 = new Customer(103,"Srikanth",23);
		c3.customerInfo();
		

		System.out.println("main method ended ");

	}

	void customerInfo() {
		System.out.println("Customer ID : " + customerId);
		System.out.println("Customer Name : " + customerName);
		System.out.println("Customer Age : " + age);
		System.out.println("Customer Phone Number : " + phone);
		System.out.println("***************************");
	}

}
