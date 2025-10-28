package com.code.day7;

import java.util.Scanner;

public class Person {
	protected  String name;
	protected int age;
	protected String gender;
	
	Person() {
		System.out.println("I am a Default Constructor");

	}
	Person(String name,int age,String gender){
		System.out.println("I am a Parameterized constructor");
		this.name=name;
		this.age=age;
		this.gender=gender;
	}
	void accept() {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Your Name: ");
		name=sc.nextLine();
		System.out.print("Enter Your Age: ");
		age=sc.nextInt();
		System.out.print("Enter Your Gender: ");
		sc.nextLine();
		gender=sc.nextLine();
		sc.close();
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", gender=" + gender + "]";
	}
	
}

