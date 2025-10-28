package com.code.day20;

enum Size {
	SMALL, MEDIUM, LARGE
}

enum Gender {
	MALE, FEMALE, NOT_DEFINED, OTHER
}

public class Person {
	private String name;
	private Gender gender;
	private Size shirtSize;

//	public static final int AGE = 45;
	public Person() {
		// Default constructor
	}

	public Person(String name, Gender gender, Size shirtSize) {
		super();
		this.name = name;
		this.gender = gender;
		this.shirtSize = shirtSize;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", gender=" + gender + ", shirtSize=" + shirtSize + "]";
	}

}