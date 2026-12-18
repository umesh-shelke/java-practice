package com.tka.dec_18;

public class Employee {

	int eid;
	String ename;
	String roll;
	double salary;

	void createEmployee(int eid, String ename, String roll, double salary) {
		this.eid = eid;
		this.ename = ename;
		this.roll = roll;
		this.salary = salary;
		System.out.println(this.ename + " >>>>>------Employee added Successfully----");

	}

	void displayEmployee() {
		System.out.println("\n------Employee Details ----");
		System.out.println("Employee Id:" + this.eid);
		System.out.println("Employee Name:" + this.ename);
		System.out.println("Employee Department:" + this.roll);
		System.out.println("Employee Salary:" + this.salary+"\n");
	}
}
