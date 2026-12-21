package com.tka.dec_21_basics_revision;

public class Program8 {
	public static void main(String[] args) {
		int a = 4;
		int b = ++a * 2 + a++ - --a;
		      //5  * 2  + 5  - 5 

		System.out.println("a: " + a);//4
		System.out.println("b: " + b);//11
		
	}
}
