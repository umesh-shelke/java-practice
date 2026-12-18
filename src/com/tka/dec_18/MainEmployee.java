package com.tka.dec_18;

public class MainEmployee {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.createEmployee(1, "Umesh Shelke", "Software Developer", 100000);
		e1.displayEmployee();
		
		Employee e2 = new Employee();
		e2.createEmployee(2, "Sundar Pichai", "CEO", 100000);
		e2.displayEmployee();
	}

}
