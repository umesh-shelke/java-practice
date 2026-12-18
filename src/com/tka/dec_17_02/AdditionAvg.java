package com.tka.dec_17_02;

public class AdditionAvg {
	
	int sum(int a,int b) {
		int c=a+b;
		return c;
	}
	
	double avg(int sum) {
		double avg=sum/2.0;
		return avg;
	}
	
	void avgsquare(double avg) {
		double avgsq=avg*avg;
		System.out.println("Avg Square:"+avgsq);
	}

}
