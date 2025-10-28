package com.code.day2;

import java.util.Scanner;

public class Ifelse1 {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		n=sc.nextInt();
		if(n%2==0) {
			System.out.println("It is even");
		}
		else {
			System.out.println("It is odd");
		}
		sc.close();
	}

}
