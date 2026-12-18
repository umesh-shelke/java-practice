package com.tka.dec_17_method_task;

public class MainMarkandPercentage {

	public static void main(String[] args) {
		int maths=97;
		int science=66;
		int history=87;
		
		MarksandPercentage obj = new MarksandPercentage();
		int total=obj.totalmarks(maths, history, science);
		System.out.println("Total Marks:"+total);
		
		obj.percentage(total);
		
		
		
		

	}

}
