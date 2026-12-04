package com.languagefundamentals.methods;

interface In1 {
	// abstract methods
	public abstract void method1();
}

class Student {
	int sid;
	String sname;
	int sage;
}

public class TestMethodsDemo4 {

	// Factory Methods
	Student getStudentInfo() {
		Student s = new Student();
		s.sid = 7;
		s.sname = "MSD";
		s.sage = 42;
		return s;
	}

	void main(String[] args) {
		System.out.println("main method stratd ");

		Student s1 = getStudentInfo();

		System.out.println(s1.sid);
		System.out.println(s1.sage);
		System.out.println(s1.sname);

		System.out.println("main method stratd ");

	}

}
