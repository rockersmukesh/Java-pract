package com.code.day3;

import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
		String favFruits[] = new String[5];
		Scanner sc = new Scanner(System.in);
		int i;
		System.out.println("Enter 5 Fruits: ");
		for(i=0;i<favFruits.length;i++) {
			favFruits[i]=sc.nextLine();
		}
		System.out.print("Fruits are: ");
		for(String fruits: favFruits) {
			System.out.print(fruits+"\t");
		}
	}

}
