package com.code.practQS;

import java.util.Scanner;

public class Pract1 {

	public static void main(String[] args) {
		int i, j,n,k;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		n=sc.nextInt();
		for (i = 1; i <= n; i++) {
			for(k=1;k<=i-1;k++) {
				System.out.print(" ");				
			}
			for (j = (2*n-i); j >=i; j--) {
				System.out.print("* ");
			}
		}
		System.out.println();
	}
}
