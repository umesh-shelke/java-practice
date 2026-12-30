package com.tka.dec_30.Animal;

public class Mammal extends Animal{

	String fur_color;
	
	public Mammal() {
		// TODO Auto-generated constructor stub
	}

	public Mammal(String name, int age,String fur_color) {
		super(name,age);
		this.fur_color = fur_color;
	}

	@Override
	public String toString() {
		return "Mammal [name=" + name + ", age=" + age + ", fur_color=" + fur_color + "]";
	}
	
	
	
}
