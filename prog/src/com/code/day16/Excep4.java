package com.code.day16;

public class Excep4 {

	public static void main(String[] args) {
		int[] arr= {5,1,7,9,8};
		try {
			int num = Integer.parseInt("hello");
			System.out.println(num);
			System.out.println("New Statement");
		}catch(StringIndexOutOfBoundsException | ArrayIndexOutOfBoundsException | NullPointerException e) {
			e.printStackTrace();
		}
	}

}
