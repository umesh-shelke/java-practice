package com.tka.dec_30.Employee;

public class Manager extends Employee {

	double hra;
	double da;

	public Manager() {
		// TODO Auto-generated constructor stub
	}

	public Manager(int id, String name, String dept, double salary,double hra, double da) {
		super(id,name,dept,salary);
		this.hra = hra;
		this.da = da;
	}

	@Override
	void getSalary() {
		double totalSalary = this.salary + this.hra + this.da;
		System.out.println("Manager Salary:" + totalSalary);
	}
	
	
	@Override
	public String toString() {
	    return "Manager [id=" + id + ", name=" + name + ", dept=" + dept
	            + ", salary=" + salary + ", hra=" + hra + ", da=" + da + "]";
	}
}
