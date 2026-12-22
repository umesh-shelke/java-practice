package com.tka.dec_22;

public class StudentRecords {

	int id;
	String name;
	float percentage;
	
	void accept(int id,String name,float percentage) {
		this.id=id;
		this.name=name;
		this.percentage=percentage;
	}
	
	void display() {
		System.out.println("\n---Student Details---");
		System.out.println("Student ID:"+this.id);
		System.out.println("Student ID:"+this.name);
		System.out.println("Student ID:"+this.percentage);
	}
	
	void greaterthan75() {
		
		if(this.percentage>75) {
			System.out.println("\n Greater Than 75%");
			System.out.println("---Student Details---");
			System.out.println("Student ID:"+this.id);
			System.out.println("Student ID:"+this.name);
			System.out.println("Student ID:"+this.percentage);
		}
	}
}
