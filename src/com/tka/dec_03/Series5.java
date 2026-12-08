package com.tka.dec_03;

public class Series5 {
public static void main(String[] args) {
	int a=0;
	int b =1;
	// fibonacci series;
	System.out.print("Fibonacci Series: ");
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
