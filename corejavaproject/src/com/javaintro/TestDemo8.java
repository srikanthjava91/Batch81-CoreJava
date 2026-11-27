package com.javaintro;

public class TestDemo8 {

	public static void main(String[] args) {
		System.out.println("Test program !!");

		TestDemo8 t1 = new TestDemo8();//
		TestDemo8 t2 = new TestDemo8();//
		TestDemo8 t3 = new TestDemo8();//

//		System.out.println(t1);//2b2fa4f7
//		System.out.println(t2);//1dbd16a6
//		System.out.println(t3);//7ad041f3
		
		t1= null;
		t2 = t3;
		
		System.out.println(t2);//7ad041f3
		System.out.println(t3);//7ad041f3

	}

}
