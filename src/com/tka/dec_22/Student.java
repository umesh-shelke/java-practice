package com.tka.dec_22;

public class Student {

	int roll_no;
	String name;
	String course;
	float percentage;
	
	void createStudent(int a,String b,String c,float d) {
		this.roll_no=a;
		this.name=b;
		this.course=c;
		this.percentage=d;
	}

	@Override
	public String toString() {
		return "Student [roll_no=" + roll_no + ", name=" + name + ", course=" + course + ", percentage=" + percentage
				+ "]";
	}
	
}
