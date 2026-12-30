package com.tka.dec_30.Animal;

public class Bird extends Animal {

	int wing_span;
	
	public Bird() {
		// TODO Auto-generated constructor stub
	}

	public Bird(String name, int age,int wing_span) {
		super(name,age);
		this.wing_span = wing_span;
	}

	@Override
	public String toString() {
		return "Bird [name=" + name + ", age=" + age + ", wing_span=" + wing_span + "]";
	}
	
	
	
}
