package com.tka.dec_03;

public class CountDigits {
public static void main(String[] args) {
	int count=0;
	int n=45210;
	while(n>0) {
		count++;
		n=n/10;
	}
	System.out.println(count);
}
}
