package com.tka.dec_17_method_task;

public class SalaryBonus {

	double annualsalary(double monthly) {
		double annual=monthly*12;
		return annual;
	}
	
	void bonus(double annual) {
		double bonus=(annual*15)/100.0;
		System.out.println("Bonus:"+bonus);
		System.out.println("Total Salary:"+(annual+bonus));
	}
}
