package com.tka.dec_22;

public class StudentInfo {

	int roll_no;
	String name;
	int marks[];
	
	void accept(int roll_no,String name,int marks[]) {
		this.roll_no=roll_no;
		this.name=name;
		this.marks=marks;
	}
	
	int  totalmarks() {
		int sum=0;
		for(int i=0;i<marks.length;i++) 
			sum=sum+marks[i];
		
		return sum;
		
		
	}
	
	double percentage( ) {
		return (totalmarks()/500.0)*100;
		
	}
	
	void display() {
		System.out.println("Student ID:"+this.roll_no);
		System.out.println("Student Name:"+this.name);
		for (int i = 0; i < marks.length; i++) {
	        System.out.println("Subject " + (i + 1) + ": " + marks[i]);
	    }
		System.out.println("Student Total Marks:"+totalmarks()+"/500");
		System.out.println("Student Percentage:"+percentage());
		
	}
	
	
	
}
