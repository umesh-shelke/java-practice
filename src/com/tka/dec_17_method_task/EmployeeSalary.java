package com.tka.dec_17_method_task;

public class EmployeeSalary {

	double da(double basic) {
		double da=(basic*10)/100;
		return da;
	}
	
	double hra(double basic) {
		double hra=(basic*15)/100;
		return hra;
	}
	
	double grosssalary(double basic,double da,double hra) {
		double gross=basic+da+hra;
		return gross;
	}
	
}
