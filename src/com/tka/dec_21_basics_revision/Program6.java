package com.tka.dec_21_basics_revision;

public class Program6 {

	public static void main(String[] args) {
		int a = 7;
		int b = a++ + a++ + ++a;
		      //7   +8 + 10

		System.out.println("a: " + a);//10
		System.out.println("b: " + b);//25

	}
}
