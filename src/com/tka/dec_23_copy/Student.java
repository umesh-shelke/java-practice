package com.tka.dec_23_copy;

public class Student {
	int roll;
	String name;
	float per;
	double grade;
	
	void accept(int roll,String name,int mark1,int mark2,int mark3) {
		this.roll=roll;
		this.name=name;
			
	}
	
	int totalmarks(int mark1,int mark2,int mark3) {
		return mark1+mark2+mark3;
	}
	
	void percentage(int total) {
		this.per=(float) ((total/300.0)*100);
		
	}
	
	void grade() {
		grade=per/10.0;
		
	}
	
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", per=" + per + ", grade=" + grade + "]";
	}
	
	
	

}
