package com.code.day13;

import java.util.HashSet;

public class Sets_Hash {

	public static void main(String[] args) {
		HashSet<Integer> numbers = new HashSet<>();
		numbers.add(50);
		numbers.add(-5);
		numbers.add(2);
		numbers.add(2);
		numbers.add(-10);
		numbers.add(50);
		numbers.add(3);
		numbers.add(2);
		numbers.add(6);
		numbers.add(80);
		numbers.add(-5);
		System.out.println("numbers: "+numbers);
		System.out.println("Size: "+numbers.size());
		numbers.remove(80);
		System.out.println("numbers after removed: "+numbers);
		System.out.println("Size: "+numbers.size());
		
		HashSet<String> names = new HashSet<>();
		names.add("Anurag");
		names.add("Akash");
		names.add("Prathamesh");
		names.add("Pranjal");
		names.add("Aarav");
		names.add("Mahesh");
		names.add("Mukesh");
		names.add("Yogesh");
		System.out.println("Names: "+names);
	}

}
