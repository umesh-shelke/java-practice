package com.tka.dec_09;

public class SumOfDigits {

	public static void main(String[] args) {
		int n=17;
		int sum=0;
		int count=0;
		while(n>0) {
			int last=n%10;
			sum=sum+last;
			n=n/10;
			count++;
			
			
		}
		System.out.println("No of Digits : "+count+"\nSum of Digits: "+sum);

	}

}
