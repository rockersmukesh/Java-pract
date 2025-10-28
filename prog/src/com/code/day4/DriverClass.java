package com.code.day4;

import java.util.Scanner;

public class DriverClass {
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.name = "Mukesh";
		p1.age = 19;
		p1.gender = "Male";

		Person p2 = new Person();
		p2.name = "Pranjal";
		p2.age = 20;
		p2.gender = "Female";

		Person p3 = new Person();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Your Name: ");
		p3.name = sc.nextLine();

		System.out.print("Enter Your Age: ");
		p3.age = sc.nextInt();

		System.out.print("Enter Your Gender: ");
		sc.nextLine();
		p3.gender = sc.nextLine();

		System.out.println("Personal Inforamation");
		System.out.println("Name: " + p3.name);
		System.out.println("Age: " + p3.age);
		System.out.println("Gender: " + p3.gender);
		sc.close();
	}
}
