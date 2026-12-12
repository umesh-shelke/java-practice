package com.tka.dec_10;

public class Neon1to10000 {

	public static void main(String[] args) {
	
		for(int n=0;n<10000;n++) {
		int temp=n;
		int square=n*n;
		
		int sum=0;
		while(square!=0) {
			int last=square%10;
			sum=sum+last;
			square=square/10;
			
		}
		if(sum==n)
			System.out.println(n);
		
		}	

	}

}
