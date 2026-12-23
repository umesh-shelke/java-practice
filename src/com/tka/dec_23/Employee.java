package com.tka.dec_23;

public class Employee {

	int eid;
	String ename;
	int age;
	double salary;
	
	void accept(int eid,String ename,int age,double salary) {
		this.eid=eid;
		this.ename=ename;
		this.age=age;
		this.salary=salary;
		
	}
	
	void updateAge(int reqAge) {
		if(reqAge>18) {
		this.age=reqAge;
		System.out.println(this.age+" age updated successfully");
	}
		else
			System.err.println(reqAge+" Invalid!, Age Should be > 18 ");
	}	
	
	void updateSalary(double reqSalary) {
		if(reqSalary>0) {
		this.salary=reqSalary;
		System.out.println(this.salary+" Salary updated successfully");
	}
		else
			System.err.println(reqSalary+" Invalid!,Salary should be > 0 ");
	}
	
	void display() {
		System.out.println("\n----Employee Details---");
		System.out.println("Employee ID:"+this.eid);
		System.out.println("Employee Name:"+this.ename);
		System.out.println("Employee Age:"+this.age);
		System.out.println("Employee Salary:"+this.salary);
	}
}
