package com.tka.dec_28;

public class EmployeeMain {

	public static void main(String[] args) {

		Employee e1=new Employee(100,"Umesh Shelke",22,500000);
		System.out.println(e1);
		System.out.println("-----------------");
		e1.setID(1012);
		e1.setName("Aditya Chavan");
		e1.setAge(5);
		e1.setSalary(100000);
		System.out.println("======================");
		System.out.println(e1.getID());
		System.out.println(e1.getName());
		System.out.println(e1.getAge());
		System.out.println(e1.getSalary());
		System.out.println("-----------------");
		System.out.println(e1);

	}

}
