package com.tka.dec_30.Person;

public class Student extends Person {

	int studentID;
	String course_enrolled;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(String name, int age,int studentID, String course_enrolled) {
		super(name,age);
		this.studentID = studentID;
		this.course_enrolled = course_enrolled;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", course_enrolled="
				+ course_enrolled + "]";
	}
	
	
	
	
}
