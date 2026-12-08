package com.tka.nov_30;

public class Leapyear {
	
	public static void main(String[] args) {
		int year=2028; 
	 if ((year %4==0 && year%100!=0) || year%400==0){
			System.out.println("year is leap="+year);
		}
		
		else {
			System.out.println("year is not leap="+year);
		}
	 
	}
	
}
