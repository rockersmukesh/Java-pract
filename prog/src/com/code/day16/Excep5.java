package com.code.day16;

public class Excep5 {

	public static void main(String[] args) {
		try{
			System.out.println("Inside try Block");
			System.out.println(15/0);
		}
			catch(ArrayIndexOutOfBoundsException | ArithmeticException e){
			e.printStackTrace();
			}
			finally{
			System.out.println("I ama finally block..");
			}
	}

}
