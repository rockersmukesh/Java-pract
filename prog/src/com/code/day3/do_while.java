package com.code.day3;

import java.util.*;

public class do_while {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num, sq;
		do {
			System.out.print("Pls enter a number to calculate sq or press -1 to exit");
			num = sc.nextInt();
			if (num == -1) {
				System.out.println("Thank you for using");
			} else {
				sq = num * num;
				System.out.println("The Square of " + num + " is " + sq);
			}
		} while (num != -1);
		sc.close();
	}
}
