package com.code.day12;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList2 {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(50);
		numbers.add(10);
		numbers.add(-6);
		numbers.add(2);
		numbers.add(3);
		numbers.add(10);
		numbers.add(80);
		numbers.add(2);
		numbers.add(-6);
		numbers.add(15);
		System.out.println("Numbers before sorting are: " + numbers);
		Collections.sort(numbers);
		System.out.println("Numbers in ASC order after sorting are: " + numbers);
		Collections.sort(numbers, Collections.reverseOrder());
		System.out.println("Numbers in DSC order after sorting are: " + numbers);

	}

}
