package com.tka.dec_30.Employee;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee(110, "Umesh Shelke", "Development", 30000);
		System.out.println(e1);
		e1.getSalary();
		System.out.println("================================");
		Manager m1=new Manager(210, "Umesh Shelke", "Development", 30000,3000,4000);
		System.out.println(m1);
		m1.getSalary();
		
	}

}
