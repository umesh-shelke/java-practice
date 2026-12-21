package com.tka.dec_21_basics_revision;

public class Program5 {

	public static void main(String[] args) {
		
		int a = 3;
		int b = ++a * a++ - --a;
		        //4 * 4     - 4

		System.out.println("a: " + a);//4
		System.out.println("b: " + b);//12
	}
}
