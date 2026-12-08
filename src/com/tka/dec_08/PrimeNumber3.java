package com.tka.dec_08;

public class PrimeNumber3 {
public static void main(String[] args) {
	int n=15;
	boolean isPrime=n>1;
	for(int i=2;i<=Math.sqrt(n);i++) {
		if(n%i==0) {
			isPrime=false;
		break;	
	}
	}
	if(isPrime)
		System.out.println(n+" :Prime Number");
	else
		System.out.println(n+": Not Prime Number");
}
}

