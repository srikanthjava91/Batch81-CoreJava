package com.javaintro;

public class TestDemo3 {

//	main method called by the JVM, but all your methods 
//	must call explicitly based on your requirements
	public static void main(String[] args) {
		System.out.println("main method started ");
		TestDemo3 t = new TestDemo3();

//		calling the method
//		static methods can call  directly 
		hello();

//		instance methods can call by using object reference variable.
		t.welcome();

//		CE : Cannot make a static reference to the non-static method welcome() from the type TestDemo3
//		welcome();

		System.out.println("main method ended ");
	}

	// static method
	public static void hello() {
		System.out.println("hello method called ");
		System.out.println("hello method called ");
		System.out.println("hello method called ");
	}

//	instance method 
	void welcome() {
		System.out.println("Welcome method called ");
		System.out.println("Welcome method called ");
		System.out.println("Welcome method called ");
	}

}
