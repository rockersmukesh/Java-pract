package com.code.day2;

import java.util.Scanner;

public class Input1 {

	public static void main(String[] args) {
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number: ");
		num = sc.nextInt();
		System.out.println("The value of num is: " + num);
		
		float flt;
		System.out.print("Enter a float number: ");
		flt = sc.nextFloat();
		System.out.println("the value of float is: "+flt);

		double pi;
		System.out.print("Enter value for pi: ");
		pi = sc.nextDouble();
		System.out.println("The value of pi is: " + pi);

		String name;
		System.out.print("Enter Your Name: ");
		sc.nextLine();
		name = sc.nextLine();
		System.out.println("Your Name is " + name);

		char alp;
		System.out.print("Enter a alphabet: ");
		alp = sc.next().charAt(0);
		System.out.println("The entered alphabet is: " + alp);
		sc.close();
	}

}
