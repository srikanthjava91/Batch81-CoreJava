package com.languagefundamentals.constructors;


//Copy Constructor : Copying one Object data into another Object to reduce duplicate code we use Copy Constructor.
/*JAVA CONSTRUCTORS – IMPORTANT RULES
VCUBE SOFTWARE SOLUTIONS | JAVA FULL STACK
1. Basic Constructor Rules
1. A constructor name must be exactly the same as the class name.
2. A constructor does not have any return type, not even void.
3. Constructors are executed automatically whenever we create an object using the new keyword.
4. Constructors are used to initialize instance variables.
5. Constructors can be overloaded.
6. Constructors cannot be inherited.
7. Constructors cannot be overridden.
8. Constructors can have access modifiers: public, protected, private and default.
9. Constructors cannot be declared as static, final or abstract.
10. Constructors are not members of a class in the same way as methods.
2. Default and No-Argument Constructor Rules
11. If a programmer does not write any constructor, the compiler provides a default constructor.
12. The compiler-provided default constructor is always a no-argument constructor.
13. If a programmer writes at least one constructor, the compiler will not provide a default constructor.
14. A programmer can explicitly write a no-argument constructor.
15. Default constructor and programmer-defined no-argument constructor are different.
3. Constructor Chaining Rules
16. We can call one constructor from another constructor using this().
17. We can call the immediate parent class constructor using super().
18. this() must be the first statement inside a constructor.
19. super() must be the first statement inside a constructor.
20. We cannot use both this() and super() explicitly in the same constructor because both must be the first statement.
21. If we don't write this() or super() explicitly, the compiler inserts an implicit super() call.
22. Constructor chaining using this() must eventually reach a constructor that invokes super().
4. Inheritance-Based Constructor Rules
23. Constructors cannot be inherited from parent to child classes.
24. Whenever we create a child-class object, the parent-class constructor is also executed.
25. Every child constructor invokes a parent constructor directly or indirectly.
26. If we don't explicitly call super(arguments), Java attempts to insert super().
27. If the parent class does not contain an accessible no-argument constructor, an implicit super() call causes a compilation error.
28. We can explicitly invoke a parameterized parent constructor using super(arguments).
29. Parent constructor execution always happens before the remaining statements of the child constructor.
30. super() calls only the immediate parent constructor, not the grandparent constructor directly. The constructor chain handles the remaining hierarchy.
5. Important Restrictions
31. We cannot use this() or super() inside a normal method.
32. We cannot directly call a constructor like a normal method.
33. We cannot create a constructor inside an interface.
34. Constructors can throw exceptions using the throws clause.
35. Constructors can be private. Example: Singleton Design Pattern.

6. Important Example – Constructor Chaining
class Parent {

    Parent() {
        System.out.println("Parent constructor");
    }

    Parent(int x) {
        System.out.println("Parent parameterized constructor");
    }
}

class Child extends Parent {

    Child() {
        this(100);
        System.out.println("Child no-arg constructor");
    }

    Child(int x) {
        super(x);
        System.out.println("Child parameterized constructor");
    }

    public static void main(String[] args) {

        Child c = new Child();

    }
}


Output:
Parent parameterized constructor
Child parameterized constructor
Child no-arg constructor


7. Most Important Interview Questions
1. What is the difference between default and no-arg constructors?
2. Can we overload constructors?
3. Can we override constructors?
4. Can constructors be inherited?
5. Can we declare a constructor as private?
6. What happens if we don't write any constructor?
7. What happens if we write a parameterized constructor without a no-arg constructor?
8. Why should this() and super() be the first statements?
9. Can we use this() and super() together?
10. What happens if the parent class has only a parameterized constructor?
Trainer's Tip: Give special importance to rules 11, 13, 18, 19, 20, 21, 26 and 27. These are frequently useful in Java interviews and coding assessments.
*/

public class Movie {

	String director;
	String hero;
	String heroine;
	double budget;
	String name;

	Movie() {

	}

	public Movie(String director, String hero, String heroine, double budget, String name) {
		super();
		this.director = director;
		this.hero = hero;
		this.heroine = heroine;
		this.budget = budget;
		this.name = name;
	}

	Movie(Movie m) {
		this.director = m.director;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.budget = m.budget;
		this.name = m.name;
	}

	public static void main(String[] args) {

		Movie m = new Movie();
		m.movieInfo();

		Movie m1 = new Movie("Rajamouli", "Mahesh babu", "Priyanka Chopra", 500000000.00, "Varanasi");
		m1.movieInfo();

		Movie m2 = new Movie(m1);
		m2.movieInfo();

	}

	void movieInfo() {
		System.out.println("Director of the Movie : " + director);
		System.out.println("Hero of the Movie : " + hero);
		System.out.println("Heroine of the Movie : " + heroine);
		System.out.println("Budget of the Movie : " + budget);
		System.out.println("Name of the Movie : " + name);
		System.out.println("***********************************");
	}

}
