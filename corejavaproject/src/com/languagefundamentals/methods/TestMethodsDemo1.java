package com.languagefundamentals.methods;

//i) No return type + No Parameters 
public class TestMethodsDemo1 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		TestMethodsDemo1 t = new TestMethodsDemo1();

		TestMethodsDemo1.hello();
		TestMethodsDemo1.welcome();

		//calling the method 
		t.hello();
		t.testInfo();

		System.out.println("main method ended ");
	}

	public static void hello() {
		System.out.println("Hello Guys, Good Morning !!");
		System.out.println("Hava a nice day !!");
		return;
	}

	public static void welcome() {
		System.out.println("Welcome to Vcube !!");
		System.out.println(" Happy to see you !!!!");

	}

	void testInfo() {
		System.out.println("Test Info method called !!");
	}

}
