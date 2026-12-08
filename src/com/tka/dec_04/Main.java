package com.tka.dec_04;

public class Main {

	public static void main(String[] args) {
		//count "number of digits" using for loop;
		int count=0;
		int n=456;
		if(n==0) count++;
		
		for(;n>0;n=n/10) {
			count++;
		}
System.out.println("Number of Digits is "+count);
	}

}
