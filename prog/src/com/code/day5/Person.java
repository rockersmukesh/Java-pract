package com.code.day5;

import java.util.Scanner;

public class Person {
	String name;
	int age;
	String gender;
	//Default Constructor
	Person() {
		System.out.println("I am a default constructor of a Person Class");
	}
	//Parameterised constructor
	
	/*
	 * Person(String n, int a, String g) {
	 * System.out.println("I am a parameterized constructor of a Person Class");
	 * name = n; age = a; gender = g; }
	 */

	
	Person(String name, int age, String gender) {
		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age: ");
		age = sc.nextInt();
		System.out.print("Enter your name: ");
		sc.nextLine();
		name = sc.nextLine();
		System.out.print("Enter your gender: ");
		gender = sc.nextLine();
	}
	
//	void display() {
//	System.out.println("Person Information");
//	System.out.println("Name = " + name);
//	System.out.println("Age = " + age);
//	System.out.println("Gender = " + gender);
//}


	@Override
	public String toString() {
		return "\n~~~Employee Information~~~\n" + "Name = " + name + "\nAge = " + age + "\nGender = " + gender + "\n";
	}
}
