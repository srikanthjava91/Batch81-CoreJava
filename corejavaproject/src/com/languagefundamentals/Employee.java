package com.languagefundamentals;

public class Employee {

	// static + primitive
	static int org_id = 555;
	// static with Object
	static String org_name = "Vcube";

	// instance + primitive
	int emp_id;
	// instance + object
	String emp_name;

	public static void main(String[] args) {

		// local + primitive
		double employee_salary = 100000.00;
		// Local + Object
		String designation = "Associate Software";
		
		int org_id = 666;
		String org_name = "VSS";

		/// Accessing static Data directly or by using class name or by using Object Reference variable
		///Note : The Recommended approach is to access static data by using class name.
		System.out.println("Organization name : " + org_name);
		System.out.println("Organization ID :  " + org_id);

		System.out.println("Organization name : " + Employee.org_name);
		System.out.println("Organization ID :  " + Employee.org_id);

//		The static field Employee.org_id should be accessed in a static way
		Employee emp1 = new Employee();
		System.out.println("Org ID : " + emp1.org_id);
		System.out.println("Org Name : " + emp1.org_name);
		
		System.out.println("----------static data, don't access by using object reference variable----------------------------");
		Employee emp2 = null;
		System.out.println("Org ID : " + emp2.org_id);
		System.out.println("Org ID : " + emp2.org_name);
		
		System.out.println("--------------------------------------");
		///Accessing the instance data, by using Object reference variable.
		///

		emp1.emp_id = 101;
		emp1.emp_name = "Rahul";
		System.out.println("Employee ID : " + emp1.emp_id);
		System.out.println("Employee Name :  " + emp1.emp_name);

	}

}
