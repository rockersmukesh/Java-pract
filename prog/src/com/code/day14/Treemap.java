package com.code.day14;

import java.util.TreeMap;

public class Treemap {

	public static void main(String[] args) {
		TreeMap<String, Integer> products = new TreeMap<>();
		products.put("Acer", 15000);
		products.put("HP", 20000);
		products.put("Apple",50000);
		products.put("Oppo", 5000);
		System.out.println("Products: "+products);
	}
}
