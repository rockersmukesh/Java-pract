package com.code.day4;
//Classes and objects
import java.util.Scanner;

public class Person {
	String name;
	int age;
	String gender;

	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Pls enter you name");
		name = sc.nextLine();
		System.out.print("Pls Enter Your Age: ");
		age = sc.nextInt();
		System.out.print("Pls enter your gender: ");
		sc.nextLine();
		gender = sc.nextLine();
	}

	void display() {
		System.out.println("---Personal Information---");
		System.out.println("Name = " + name);
		System.out.println("Age = " + age);
		System.out.println("Gender = " + gender);
	}
}
