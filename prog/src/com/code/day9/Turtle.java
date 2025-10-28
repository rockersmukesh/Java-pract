package com.code.day9;

public class Turtle extends Animal implements LandAnimal,WaterAnimal {

	@Override
	public void swim() {
		// TODO Auto-generated method stub
		System.out.println("I can swim in water");
	}

	@Override
	public void specs() {
		// TODO Auto-generated method stub
		System.out.println("I am a turtle which can walk on land and swin in water");
		
	}

	@Override
	public void walk() {
		// TODO Auto-generated method stub
		System.out.println("I can walk in surface");
	}

}
