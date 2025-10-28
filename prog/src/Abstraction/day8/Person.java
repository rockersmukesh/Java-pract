package Abstraction.day8;

import java.util.Scanner;

public abstract class Person {
	protected String name;
	protected int age;
	protected String gender;
//	final int User;

	Person() {
		System.out.println("I am a Default Constructor");

	}

	Person(String name, int age, String gender) {
		System.out.println("I am a Parameterized constructor");
		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Your Name: ");
		name = sc.nextLine();
		System.out.print("Enter Your Age: ");
		age = sc.nextInt();
		System.out.print("Enter Your Gender: ");
		sc.nextLine();
		gender = sc.nextLine();
		sc.close();
	}

	abstract void calculateSalry();

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", gender=" + gender + "]";
	}
	public final void message() {
		System.out.println("I am a message fun in Person class");
	}

}
