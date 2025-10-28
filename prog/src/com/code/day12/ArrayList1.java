package com.code.day12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayList1 {
	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		System.out.println("Names are: "+names);
		names.add("Visnesh");
		names.add("Yash");
		names.add("Pranjal");
		names.add("Mukesh");
		names.add("Yogesh");
		names.add("Sahil");
		names.add("Aman");
		System.out.println("Names are: "+names);
		
		names.add(1,"Payal");
		System.out.println("Names are: "+names);
		names.addFirst("Bala");
		System.out.println("Names are: "+names);
		
		ArrayList<String> favNames=new ArrayList<>();
		favNames.add("Abdul");
		favNames.add("Ram");
		names.addAll(2,favNames);
		names.add("Yash");
		System.out.println("Names are: "+names);
		
		System.out.println("Length of list is: "+names.size());
		System.out.println("Elements are deleted: "+names.remove(2));
		System.out.println("Names are: "+names);
		System.out.println("Yash removed"+names.remove("Yash"));
		System.out.println("Names are: "+names);
		System.out.println("Removed Last element: "+names.removeLast());
		System.out.println("Names are: "+names);
		Collections.sort(names);
		System.out.println(names);
		//three ways we can use
		//enhance forloop
		System.out.println("Names using enhance for loops");
		for(String tempName:names){
			System.out.println(tempName);
		}
		
		Iterator<String> it=names.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//foreach loop
		System.out.println("Names using forEach(): ");
		names.forEach(name->System.out.println(name));
	}
}
