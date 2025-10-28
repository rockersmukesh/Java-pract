package com.code.day3;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,9,1,7,3};
//		int[] arr = new int[5];
		System.out.println("Length of array is " + arr.length);
//		arr[0] = 10;
//		arr[1] = 7;
//		arr[2] = 5;
//		arr[3] = 8;
//		arr[4] = 3;
//		for (int i = 0; i < arr.length; i++) {
//			System.out.print(arr[i] + "\t");
//		}
		for (int i = 4; i < arr.length; i--) {
			System.out.print(arr[i] + "\t");
		}
	}

}
