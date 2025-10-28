package com.code.day14;

import java.util.ArrayDeque;
import java.util.Deque;

public class myDeque {

	public static void main(String[] args) {
		Deque<Integer> myDeq = new ArrayDeque<>();
		myDeq.add(10);
		myDeq.add(15);
		myDeq.add(35);
		myDeq.add(-20);
		System.out.println("Numbers are: "+myDeq);
		myDeq.addFirst(30);
		myDeq.addLast(50);
		System.out.println("Numbers are: "+myDeq);
		System.out.println("Deleted element is: "+myDeq.poll());
		System.out.println("Numbers are: "+myDeq);
		System.out.println("Deleted element is: "+myDeq.pollFirst());
		System.out.println("Deletedb element is: "+myDeq.pollLast());
		
	}

}
