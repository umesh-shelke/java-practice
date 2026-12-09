package com.tka.dec_09;

public class SumofEven {
public static void main(String[] args) {
	int num=10;
	int sum=0;
	int i=0;
	while(i<=num) {
		sum=sum+i;
		i+=2;
	}
	System.out.println("Sum of Even Numbers:"+sum);
}
}
