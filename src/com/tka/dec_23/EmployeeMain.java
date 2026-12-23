package com.tka.dec_23;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee e1=new Employee();
		e1.accept(1, "Umesh", 21, 200000);
		e1.display();
		e1.updateAge(22);
		e1.updateSalary(50000);
		e1.display();
		e1.updateAge(18);
		e1.updateSalary(-1545544);
		e1.display();

	}

}
