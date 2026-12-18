package com.tka.dec_17_02;

public class MainAddAvg {
	
	public static void main(String[] args) {
		
		int num1=10;
		int num2=5;
		
		AdditionAvg obj= new AdditionAvg();
		
		int sumResult=obj.sum(num1, num2);
		System.out.println("Sum:"+sumResult);
		
		double avg=obj.avg(sumResult);
		System.out.println("Average:"+avg);
		
		    obj.avgsquare(avg);
		
	}

}
