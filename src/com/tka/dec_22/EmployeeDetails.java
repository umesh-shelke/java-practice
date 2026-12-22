package com.tka.dec_22;

public class EmployeeDetails {
//	Create an Employee class with fields emp_id, emp_name, age, salary.
//	• Implement accept_data() and display_data() methods. 
//	• Create an object, accept employee information, and display it.

	int emp_id;
	String emp_name;
	int age;
	double salary;
	
	void accept_data(int emp_id,String emp_name,int age,double salary) {
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.age=age;
		this.salary=salary;
	}
	
	void display_data() {
		System.out.println("-----Employee Details---");
		System.out.println("Employee ID:"+this.emp_id);
		System.out.println("Employee Name:"+this.emp_name);
		System.out.println("Employee Age:"+this.age);
		System.out.println("Employee Salary:"+this.salary);
	}
}
