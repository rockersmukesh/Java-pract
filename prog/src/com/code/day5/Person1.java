package com.code.day5;

public class Person1 {
	private String name;
	private int age;
	private String gender;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Person1(String name, int age, String gender) {
		System.out.println("Parameterized Constructor of Person1");
		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Person1 (name = " + name + ",age = " + age + ",gender = " + gender + ("\n");
	}
}