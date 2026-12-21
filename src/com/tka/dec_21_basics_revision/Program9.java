package com.tka.dec_21_basics_revision;

public class Program9 {
	public static void main(String[] args) {
		
		int a = 6;
		int b = a++ - --a + ++a * 2;
		        //6 -  6  + 7  *2

		System.out.println("a: " + a);//7
		System.out.println("b: " + b);//14
		
	}
}
