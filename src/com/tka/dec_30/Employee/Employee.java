package com.tka.dec_30.Employee;

public class Employee {

	int id;
	String name;
	String dept;
	double salary;
	
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}


	public Employee(int id, String name, String dept, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}
	
	void getSalary() {
		
		System.out.println("Employee Salary:"+this.salary);
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + "]";
	}
	
	
	
}
