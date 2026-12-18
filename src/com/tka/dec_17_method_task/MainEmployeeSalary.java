package com.tka.dec_17_method_task;

public class MainEmployeeSalary {

	public static void main(String[] args) {
		int basic = 30000;
		EmployeeSalary obj = new EmployeeSalary();

		System.out.println("Basic Salary:" + basic);
		int da = obj.da(basic);
		System.out.println("DA:" + da);

		int hra = obj.hra(basic);
		System.out.println("HRA:" + hra);

		int gross = obj.grosssalary(basic, da, hra);
		System.out.println("Gross Salary:" + gross);

	}

}
