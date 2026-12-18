package com.tka.dec_17_method_task;

public class MainBonus {

	public static void main(String[] args) {
	
		double monthly=30000;
		SalaryBonus obj=new SalaryBonus();
		double ans=obj.annualsalary(monthly);
		
		obj.bonus(ans);

	}

}
