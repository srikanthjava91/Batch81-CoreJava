package com.languagefundamentals.constructors;

//Q) Already, we have a default constructor then why we need have to create no arg constructor..?  
public class Employee {

	int eid;
	String ename;
	double esal;
	int eage;

	// parameterized constructor
	Employee(int eid, String ename, double esal, int eage) {
		System.out.println("Parameterized constructor ");
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.eage = eage;
	}

	///	Ans 1: Instead of JVM providing the default values, as a developer, 
///we want to assign the values for our data we can go for no-arg constructor.
///		Ans 2: Whenever we have a parameterized constructor, Java Compiler will not create a default constructor,
///But, We want to create a normal object without passing any values, we must need to have a no-arg constructor.  
///otherwise we will get a compile time error.
	Employee() {
		System.out.println("no arg construcor called ");
		eid = 100;
		ename = "unknown";
		esal = 10000.00;
		eage = 21;
	}

	void main(String[] args) {
		System.out.println("main method strated ");

//		Employee emp1 = new Employee();
//		emp1.employeeInfo();

		Employee emp2 = new Employee(1, "Srikanth", 100000.00, 26);
		emp2.employeeInfo();

		System.out.println("main method ended ");
	}

	void employeeInfo() {
		System.out.println("Employee ID : " + eid);
		System.out.println("Employee Name : " + ename);
		System.out.println("Employee Salary : " + esal);
		System.out.println("Employee Age : " + eage);
		System.out.println("************************************");
	}

}
