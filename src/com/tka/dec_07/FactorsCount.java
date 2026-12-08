package com.tka.dec_07;

public class FactorsCount {
public static void main(String[] args) {
	int num=7;
	int count=0;
	for(int i=1;i<=num;i++) 
		if(num%i==0)
			count++;
		System.out.println("Count:" +count);	
	
}
}
