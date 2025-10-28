package com.code.day3;

import java.util.Scanner;

public class Array2 {

	public static void main(String[] args) {
		int[] myArr = new int[6];
		int i;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter 6 element: ");
		for(i=0;i<myArr.length;i++) {
			myArr[i]=sc.nextInt();
		}
		
		System.out.println("Elements are: ");
		for(i=0;i<myArr.length;i++) {
			System.out.print(myArr[i]+"\t");
		}
	}

}
