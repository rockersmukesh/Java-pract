package com.code.day13;

import java.util.LinkedList;

public class LinkedListExp1 {

	public static void main(String[] args) {
		LinkedList<Integer> numbers= new LinkedList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(-8);
		numbers.add(10);
		numbers.add(30);
		numbers.add(2);
		numbers.add(10);
		numbers.add(-6);
		numbers.add(10);
		System.out.println(numbers);
		numbers.add(2,15);
		System.out.println(numbers);
		System.out.println("Deleted element is: "+numbers.remove());
		System.out.println(numbers);
		numbers.remove((Object) 10);
		System.out.println(numbers);
		System.out.println("This element will be deleted if remove fun is called: "+numbers.peek());
		
//		LinkedList<Integer> newList = numbers;
//		System.out.println("New list is: "+newList) ;
//		newList.clear();
//		System.out.println("New list after clear() call: "+newList);
//		System.out.println("Number list after clear() call: "+numbers);
		
		LinkedList<Integer> newList = (LinkedList<Integer>)numbers.clone();
		System.out.println("New List is: "+newList);
		newList.clear();
		System.out.println("New list after clear() call: "+newList);
		System.out.println("Numbers list after clear() call: "+numbers);
	}
}
