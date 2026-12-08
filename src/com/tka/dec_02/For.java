package com.tka.dec_02;

public class For {
public static void main(String[] args) {
	int i=0;
	for( i=11;i<=15;++i) {
		int b=i--;
		System.out.println(b++);
		i++;
	}
}
}
