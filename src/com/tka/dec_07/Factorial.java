package com.tka.dec_07;

public class Factorial {
public static void main(String[] args) {
	int num=13;
	long fact=1;
	for(int i=1;i<=num;i++) 
		fact=fact*i;
		
	System.out.print("Factorial of "+ num+" is " +fact);
}
}
