package com.tka.dec_22;

public class StudentCalculator {
    int id;
     String name;
	float mark1;
	float mark2;
	float mark3;
	
	void accept(int id,String name,float mark1,float mark2,float mark3) {
		this.id=id;
		this.name=name;
		this.mark1=mark1;
		this.mark2=mark2;
		this.mark3=mark3;
		
	}
	
	float totalmarks() {
		return this.mark1+this.mark2+this.mark3;
		
		
	}
	
	double percentage( ) {
		return (totalmarks()/300.0)*100;
		
	}
	
	void display() {
		System.out.println("Student ID:"+this.id);
		System.out.println("Student Name:"+this.name);
		System.out.println("Student Percentage:"+percentage());
		
	}

}
