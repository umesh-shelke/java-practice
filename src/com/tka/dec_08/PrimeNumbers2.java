package com.tka.dec_08;

public class PrimeNumbers2 {
public static void main(String[] args) {
	int n=100;
	int count=0;
	for(int j=1;j<=n;j++) {
	for(int i=1;i<=n;i++) {
		if(n%i==0)
			count++;
	}
	if(count==2)
		System.out.println(j+" : Prime Number"+" ");
	else
		System.out.println(j+" :Not Prime Number"+" ");
	}
}
}
