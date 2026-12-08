package com.tka.dec_03;

public class SumofDigits {
public static void main(String[] args) {
	int n=-456;
	n = Math.abs(n); //make absolute values;
	int sum=0;
	int count=0;
	while(n>0) {
		int last=n%10;
		count++;
		sum=sum+last;
		n=n/10;
	}
	System.out.println("No.of Digits: "+count);
	System.out.println("Sum of Digits: "+sum);
}
}
