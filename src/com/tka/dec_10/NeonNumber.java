package com.tka.dec_10;

public class NeonNumber {

	public static void main(String[] args) {
	
		int n=9;
		int temp=n;

		int square=n*n;
		
		int sum=0;
		while(square!=0) {
			int last=square%10;
			sum=sum+last;
			square=square/10;
			
		}
		if(sum==n)
			System.out.println("Neon number");
		else
			System.out.println("Not neon Number");
		

	}

}
