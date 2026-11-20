package com.javaintro;

public class TestDemo5 {

	// static reference variable
	static TestDemo5 t = new TestDemo5();

	// static block
	static {
		System.out.println("static block 1 ");
		TestDemo5 t = new TestDemo5();
	}

	// instance block
	{
		System.out.println("instance block 1");
	}

	void main(String[] args) {
		System.out.println("main method started from TestDemo5!!");
		
		TestDemo6 t = new TestDemo6();
		t.main(10);

		System.out.println("main method ended !!");
	}
}
