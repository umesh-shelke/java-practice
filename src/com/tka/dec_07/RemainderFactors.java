package com.tka.dec_07;

public class RemainderFactors {
public static void main(String[] args) {
	int num=7;
System.out.print("Remainder Factors of "+num+" is : ");
	for(int i=1;i<=num;i++) {
		if(num%i==0)
			System.out.print(i+" ");
	}
}
}
