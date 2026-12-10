package com.languagefundamentals.constructors;

//Parent or Super or Base 
class Animal {
	String breed = null;
	int age = 0;

	public static void main(String[] args) {
		System.out.println("Animal class main method staretd ");

		System.out.println("Animal class main method ended ");
	}

}

//Child or Sub or Derived 
public class Dog extends Animal {

	String breed = "German Shepherd";
	int age = 4;

	public static void main(String[] args) {
		System.out.println("Dog class main method staretd ");

		Dog d1 = new Dog();
		d1.dogInfo();

		// Cannot use super in a static context
		// Cannot use this in a static context
//		System.out.println("Breed of the Dog : " + super.breed);
//		System.out.println("Age of the DOg : " + super.age);
//		System.out.println("-----------------child-----------");
//		System.out.println("Breed of the Dog : " + this.breed);
//		System.out.println("Age of the DOg : " + this.age);

		System.out.println("Dog class main method ended ");
	}

	void dogInfo() {
		System.out.println("Breed of the Dog : " + super.breed);
		System.out.println("Age of the DOg : " + super.age);
		System.out.println("-----------------child-----------");
		System.out.println("Breed of the Dog : " + this.breed);
		System.out.println("Age of the DOg : " + this.age);
	}

}
