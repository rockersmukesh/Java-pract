package com.code.day2;

import java.util.Scanner;

public class Ifelse2 {

	public static void main(String[] args) {
		int year;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a year: ");
		year=sc.nextInt();
		if(year%4==0 && year%100!=0 || year%400==0) {
			System.out.println("It is leap year.");
		}
		else {
			System.out.println("It is not leap year.");
		}
		sc.close();
	}

}
