package com.tka.dec_29;

public class Student  extends Person {

	String  course;
	float per;
	
	public Student() {
		
	}

	public Student(int adharId,String name,int age,String course, float per) {
		super(adharId,name,age);
		this.course = course;
		this.per = per;
		System.out.println("Student Registered Successfully!!");
	}

	
	public String toString() {
		return "Student [adharId="+ adharId+" ,Name="+ name+" ,Age="+ age+" ,course=" + course + ", per=" + per + "]";
	}
	
	void msg() {
		super.msg();
	}
	
	
	
	
	
	
}
