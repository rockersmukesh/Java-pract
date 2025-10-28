package com.code.day13;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList<>();
		names.add("Aakash");
		names.add("Pratik");
		names.add("Shivam");
		names.add("Ganesh");
		names.add("Pranjal");
		System.out.println(names);
		
		System.out.println("Is ganesh present in my list? "+names.contains("Ganesh"));
		
		System.out.println("Is vicky present in my list? "+names.contains("Vicky"));
		
		names.clear();
		System.out.println(names);
	}

}
