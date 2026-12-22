package com.tka.dec_22;

public class Employee {

	int id;
	String name;
	int age;
	double salary;
	
	void accept(int id,String name,int age,double salary) {
		this.id=id;
		this.name=name;
		this.age=age;
		this.salary=salary;
			
	}
	
	void display() {
		System.out.println("-----Employee Details---");
		System.out.println("Employee ID:"+this.id);
		System.out.println("Employee Name:"+this.name);
		System.out.println("Employee Age:"+this.age);
		System.out.println("Employee Salary:"+this.salary);
	}
}
