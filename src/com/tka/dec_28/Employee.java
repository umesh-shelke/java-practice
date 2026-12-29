package com.tka.dec_28;

public class Employee {

	private int id;
	private String name;
	private int age;
	private double salary;
	
	public Employee(){}
	
	public Employee(int id,String name,int age,double salary){
		this.id=id;
		this.name=name;
		this.age=age;
		this.salary=salary;
		
	}
	
	//ID
	public void setID(int id) {
		if(id>0) {
			this.id=id;
			System.out.println(id+" ID updated Successfully");
		}
		else
			System.err.println(id +" Invalid ID");
	}
	
	public int getID() {
		return id;
	}
	
	//Name
	public void setName(String name) {
		if(name!=null) {
			this.name=name;
			System.out.println(name+" Name updated Successfully");
		}
		else
			System.err.println(name+" Invalid Name");
	}
	
	public String getName() {
		return name;
	}
	
	//Age
	public void setAge(int age) {
		if(age>18) {
			this.age=age;
			System.out.println(age+" Age updated Successfully");
		}
		else
			System.err.println(age +" Invalid Age");
	}
	
	public int getAge() {
		return age;
	}
	

	//Salary
	public void setSalary(double salary) {
		if(salary>0) {
			this.salary=salary;
			System.out.println(salary+" Salary updated Successfully");
		}
		else
			System.err.println(salary +" Invalid Salary");
	}
	
	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
	
	

	
	
	
	
	
}
