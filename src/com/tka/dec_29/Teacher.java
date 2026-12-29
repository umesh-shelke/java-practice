package com.tka.dec_29;

public class Teacher  extends Person{

	
	String spec;
	double fees;
	
	public Teacher() {
		// TODO Auto-generated constructor stub
	}

	public Teacher(int adharId, String name, int age,String spec, double fees) {
		super(adharId,name,age);
		this.spec = spec;
		this.fees = fees;
		System.out.println("Teacher Registered Successfully!!!");
	}

	@Override
	public String toString() {
		return "Teacher [adharId=" + adharId + ", name=" + name + ", age=" + age + ", spec=" + spec + ", fees=" + fees
				+ "]";
	}
	
	
	
	
}
