package com.tka.dec_17_method_task;

public class MarksandPercentage {

	int totalmarks(int a,int b,int c) {
		int total=a+b+c;
		return total;
		
	}
	
	void percentage(int total) {
		
		double percent=(total/3.0);
		System.out.printf("Percentage: %.2f%%",percent);
		
	}
	
	
}
