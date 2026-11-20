package com.javaintro;

//Note : 
//java.lang package classes available directly in any java file, we no need to import
public class TestDemo1 {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Welcome to TestDemo1 started ");

		// Bootstrap class loader loaded below two classes from Java Home
		System.out.println(Class.forName("java.lang.String"));
		System.out.println(Class.forName("java.lang.System"));

		// Application class loader loaded below two classes from Class
//		path
		System.out.println(Class.forName("com.javaintro.HelloWorld"));
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));

		System.out.println("Welcome to TestDemo1 ende ");

	}

}
