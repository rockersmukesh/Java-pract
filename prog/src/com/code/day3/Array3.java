package com.code.day3;

import java.util.Scanner;

public class Array3 {

	public static void main(String[] args) {
		int myArr[] = new int[6];
		Scanner sc = new Scanner(System.in);
		int i;
		System.out.print("Enter elements: ");
		for (i = 0; i < myArr.length; i++) {
			myArr[i] = sc.nextInt();
		}
		System.out.println("Elements are: ");
		for (int tempArray : myArr) {
			System.out.print(tempArray + "\t");
		}
	}
}
