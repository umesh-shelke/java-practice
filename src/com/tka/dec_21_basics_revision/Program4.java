package com.tka.dec_21_basics_revision;

public class Program4 {

	public static void main(String[] args) {
		
		int a = 8;
		int b = a-- + --a + a++;
		         //8 + 6 + 6 

		System.out.println("a: " + a);//7
		System.out.println("b: " + b);//20
	}
}
