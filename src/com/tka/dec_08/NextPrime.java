package com.tka.dec_08;

public class NextPrime {

	public static void main(String[] args) {
		int n=5;
		n++;
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				n++;
				i=2;
		}
	
			else continue;
		}
		if(n<2)
			System.out.println(2+" :Prime Number");
		else
			System.out.println(n +" :Prime Number");
		
		
	}
	}




