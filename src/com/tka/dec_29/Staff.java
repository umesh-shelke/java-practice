package com.tka.dec_29;

public class Staff extends Person {

	String dept;
	double salary;
	
	public Staff() {
		
	}

	public Staff(int adharId, String name, int age,String dept, double salary) {
		super(adharId,name,age);
		this.dept = dept;
		this.salary = salary;
		System.out.println("Staff Registered Successfully!!");
	}

	@Override
	public String toString() {
		return "Staff [adharId=" + adharId + ", name=" + name + ", age=" + age + ", dept=" + dept + ", salary=" + salary
				+ "]";
	}

	
	
	
	
	
	
	
}
