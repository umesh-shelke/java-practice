package com.tka.dec_26_sat;

public class Student {

	int roll;
	String name;
	String course;
	double fees;
	
	void accept(int roll,String name,String course,double fees) {
		this.roll=roll;
		this.name=name;
		this.course=course;
		this.fees=fees;
		
	}
	
	void display() {
		System.out.println("Student Roll No.:"+this.roll);
		System.out.println("Student Name:"+this.name);
		System.out.println("Student Course:"+this.course);
		System.out.println("Student Fees Paid:"+this.fees);
	}
}
