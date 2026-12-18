package com.tka.dec_18;

public class Student {

	int sid;
	String sname;
	String branch;
	int roll_no;

	void createStudent(int sid, String sname, String branch, int roll_no) {
		this.sid = sid;
		this.sname = sname;
		this.branch = branch;
		this.roll_no = roll_no;

		System.out.println("\n-------Student added Successfully-----\n ");

	}

	void displayStudent() {
		System.out.println("Student Id:" + this.sid);
		System.out.println("Student Name:" + this.sname);
		System.out.println("Student Branch:" + this.branch);
		System.out.println("Student Roll No.:" + this.roll_no);

	}
}
