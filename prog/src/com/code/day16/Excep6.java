package com.code.day16;

public class Excep6 {
	public static void main(String[] args) {
	try{
		System.out.println("Inside try");
		System.out.println(15/0);
		} 
		finally{
		System.out.println("Inside Finally...");
		}
		System.out.println("Outside finally");
}
}