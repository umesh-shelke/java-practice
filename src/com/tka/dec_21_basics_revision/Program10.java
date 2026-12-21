package com.tka.dec_21_basics_revision;

public class Program10 {
	public static void main(String[] args) {
		int a = 5;
		int b = a++ + ++a * a-- - --a;
		       //5  +  7  *7   -  5  

		System.out.println("a: " + a);//5
		System.out.println("b: " + b);//14
	}
}
