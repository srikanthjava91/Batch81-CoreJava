package com.opeators;

class A {

}

class B extends A {

}

///instanceof is a keyword and also a Operator
///instanceof Operator, checks whether the reference is Specified Object related or it's Parent.
///if the reference Specified Object or it's Parent then return true or else false or CE depends.
public class TestInstanceOfOpDemo1 {

	public static void main(String[] args) {

		Integer i = 100;
		System.out.println(i instanceof Integer);// true
		System.out.println(i instanceof Number);// true
		System.out.println(i instanceof Object);//true
		///CE : Incompatible conditional operand types Integer and Double
//		System.out.println(i instanceof Double);
		///CE : Incompatible conditional operand types Integer and String
//		System.out.println(i instanceof String);
		System.out.println(null instanceof Integer);//false
		
		B b = new B();
		A a = new A();
		
		System.out.println(b instanceof B );
		System.out.println(b instanceof A );
		
		System.out.println(a instanceof A);//true
		System.out.println(a instanceof B);//false
		
		

	}

}
