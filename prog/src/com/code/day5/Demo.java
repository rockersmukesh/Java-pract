package com.code.day5;
//Static keyword
public class Demo {
	//static String college="SPR";
	static int count=0;
	Demo(){
		System.out.println("Obj created");
		count++;
	}
	public static void myFun() {
		System.out.println("I am a static function can be access with the class name.");
	}
}
