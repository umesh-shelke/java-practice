package com.tka.dec_08;

public class PrimeNumber3 {
public static void main(String[] args) {
	int n=2;
	boolean isPrime=true;
	for(int i=2;i<Math.sqrt(n);i++) {
		if(n%i==0)
			isPrime=false;
		break;	
	}
	if(isPrime==true && n!=0 && n!=1)
		System.out.println(n+" :Prime Number");
	else
		System.out.println(n+": Not Prime Number");
}
}
