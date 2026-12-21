package com.tka.dec_21_basics_revision;

public class Program2 {

	public static void main(String[] args) {
		

		int a = 10;//11
		int b = a++ + ++a - a--;//
		       //10 + 12  -12 =10

		System.out.println("a: " + a);//11
		System.out.println("b: " + b);//10
	}

}
