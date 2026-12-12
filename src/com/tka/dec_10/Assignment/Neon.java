package com.tka.dec_10.Assignment;

public class Neon {
public static void main(String[] args) {
	int num=9;
	int sq=num*num;
	int sum=0;
	while(sq!=0) {
		int last=sq%10;
		sum=sum+last;
		sq=sq/10;
		
	}
	if(sum==num) 
		System.out.println(num+" Neon");	
	else
		System.out.println(num+" Not Neon");
}
}
