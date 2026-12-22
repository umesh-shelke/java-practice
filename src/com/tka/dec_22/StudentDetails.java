package com.tka.dec_22;

public class StudentDetails {

	int roll_no;
	String name;
	double percentage;

	void accept_data(int roll_no, String name, double percentage) {
		this.roll_no = roll_no;
		this.name = name;
		this.percentage = percentage;

	}

	void display_data() {
		System.out.println("---Student Details----");
		System.out.println("Student Roll No.:" + this.roll_no);
		System.out.println("Student Name:" + this.name);
		System.out.println("Student Percentage:" + this.percentage+"%");
	}

}
