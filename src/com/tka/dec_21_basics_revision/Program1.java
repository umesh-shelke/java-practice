package com.tka.dec_21_basics_revision;

public class Program1 {

	public static void main(String[] args) {
		
		int a = 5; //9
		int b = ++a - a++ + ++a - a++; //0

		System.out.println("a: " + a);// guess:1
		System.out.println("b: " + b);// guess:0

	}

}
