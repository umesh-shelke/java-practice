package com.tka.dec_30.Person;

public class Professor extends Person {
	
int employeeID;
String department;

public Professor() {
	// TODO Auto-generated constructor stub
}

public Professor(String name, int age,int employeeID, String department) {
	super(name,age);
	this.employeeID = employeeID;
	this.department = department;
}

@Override
public String toString() {
	return "Professor [name=" + name + ", age=" + age + ", employeeID=" + employeeID + ", department=" + department
			+ "]";
}



	
}
