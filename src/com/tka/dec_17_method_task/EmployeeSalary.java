package com.tka.dec_17_method_task;

public class EmployeeSalary {

	int da(int basic) {
		int da=(basic*10)/100;
		return da;
	}
	
	int hra(int basic) {
		int hra=(basic*15)/100;
		return hra;
	}
	
	int grosssalary(int basic,int da,int hra) {
		int gross=basic+da+hra;
		return gross;
	}
	
}
