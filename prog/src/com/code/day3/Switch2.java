package com.code.day3;

import java.util.*;

public class Switch2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char vowel;
		System.out.print("Enter a alphabet: ");
		vowel = sc.next().charAt(0);
		switch (vowel) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':
			System.out.println("It is vowel");
			break;
		default:
			System.out.println("It is consonant");

		}
		sc.close();
	}
}
