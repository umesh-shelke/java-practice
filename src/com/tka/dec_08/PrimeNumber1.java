package com.tka.dec_08;

public class PrimeNumber1 {
public static void main(String[] args) {
	int n=2;
	int count=0;
	for(int i=1;i<=n;i++) {
		if(n%i==0)
			count++;
	}
	if(count==2)
		System.out.print("Prime Number"+" ");
	else
		System.out.println("Not Prime Number"+" ");
}
}
