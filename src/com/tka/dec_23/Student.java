package com.tka.dec_23;

public class Student {

	int roll;
	String name;
	String course;
	float per;
	
	void createStudent(int roll,String name,String course,float per) {
		this.roll=roll;
		this.name=name;
		this.course=course;
		this.per=per;
	}
	
	void updateName( String reqName) {
		this.name=reqName;
		System.out.println(this.name+" name updated successfully!\n");
	}
	
	void updateCourse(String reqCourse) {
		this.course=reqCourse;
		System.out.println(this.course+" course updated successfully!\n");
		
	}
	
	void updatePer(float reqPer) {
		if(reqPer>=0 && reqPer<=100) {
		this.per=reqPer;
		System.out.println(this.per+" % updated successfully!\n");
		
	}
		else {
			System.err.println(reqPer+ " Invalid Percentage plz enter valid\n");
		}
	
	
	}

	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", course=" + course + ", per=" + per + "]";
	}
	
	
}
