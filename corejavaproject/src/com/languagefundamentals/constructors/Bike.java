package com.languagefundamentals.constructors;

//Constructor chaining 
public class Bike {

	String brand;
	String model;
	String color;
	double price;
	int year;

	{
		System.out.println("Good Morning Have a nice day !!");
	}

	// five arg constructor
	public Bike(String brand, String model, String color, double price, int year) {
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
		this.year = year;
	}

	// four arg constructor
	public Bike(String brand, String model, String color, double price) {
		this(brand, model, color, 100000.00, 2026);
	}

	// three constructor
	public Bike(String brand, String model, String color) {
		System.out.println("Three-arg constructor called ");
		this(brand, model, color, 100000.00);
	}

	// two arg constructor
	public Bike(String brand, String model) {
		System.out.println("Two-arg constructor called ");
		this(brand, model, "unknown");
	}

	// one arg constructor
	Bike(String brand) {
		System.out.println("one-arg constructor called ");
		this(brand, "unknown");
	}

	// no-arg constructor
	Bike() {
		System.out.println("no-arg constructor called ");
		this("unknown");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		Bike b1 = new Bike();
		b1.bikeInfo();

		Bike b2 = new Bike("Yamaha");
		b2.bikeInfo();

		Bike b3 = new Bike("Yamaha", "FZ-S");
		b3.bikeInfo();

		Bike b4 = new Bike("Yamaha", "FZ-S", "Green");
		b4.bikeInfo();

		Bike b5 = new Bike("Yamaha", "FZ-S", "Green", 200000.00);
		b5.bikeInfo();

		Bike b6 = new Bike("RE", "Classic", "Black", 300000.00, 2026);
		b6.bikeInfo();

		System.out.println("main method ended ");
	}

	void bikeInfo() {
		System.out.println("Brand of the Bike : " + brand);
		System.out.println("Model of the Bike : " + model);
		System.out.println("Color of the Bike : " + color);
		System.out.println("Price of the Bike : " + price);
		System.out.println("Year of the Bike : " + year);
		System.out.println("**********************************");
	}

}
