package com.tka.dec_03;

public class FibonacciSeries {
public static void main(String[] args) {
	int a=0;
	int b =1;
	System.out.print(a+" ");
	System.out.print(b+" ");
	
	for(int i=3;i<=9;i++) {
		int next =a+b;
		System.out.print(next+" ");
		a=b;
		b=next;
	}
	
}
}
