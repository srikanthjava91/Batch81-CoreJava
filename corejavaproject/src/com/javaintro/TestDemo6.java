package com.javaintro;

public class TestDemo6 extends Object {

	// Native methods do not specify a body
//	native void hello();

	{
		System.out.println("instance block called from TestDemo6");
	}

	public void main(String[] args) {
		System.out.println("main method started with String args");
//		hello();
		main(10);
		main(20);
		main(10);
		main(10);
		main(10);
		main(10);
		main(10);

	}

	// instance method
	void main(int a) {
		a = 100;
		int b = 200;
		int sum = a + b;
		System.out.println("main method started from TestDemo6!!" + sum);

	}

	static {
		System.out.println("static block called from TestDemo6");
	}
}
